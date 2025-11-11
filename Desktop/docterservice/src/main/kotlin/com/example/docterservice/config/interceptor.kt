package com.example.docterservice.config

import com.example.docterservice.Modal.DEnum.UserType
import com.example.docterservice.Service.AuthService
import com.example.docterservice.config.annotation.AuthIgnore
import com.example.docterservice.config.annotation.AuthLevel
import com.example.docterservice.util.SystemError
import jakarta.servlet.http.HttpServletRequest
import jakarta.servlet.http.HttpServletResponse
import org.slf4j.LoggerFactory
import org.springframework.stereotype.Component
import org.springframework.web.method.HandlerMethod
import org.springframework.web.servlet.HandlerInterceptor


fun verification(request: HttpServletRequest, level: UserType, authService: AuthService, log: org.slf4j.Logger) {
    try {
        val token = request.getHeader("Authorization") ?: request.cookies?.find { it.name == "token" }?.value

        val user = authService.verifyToken(token ?: throw SystemError("尚未登录"))

        // 接口的权限级别
        if (user.type.level < level.level) {
            throw SystemError("权限不足")
        }
    } catch (e: Exception) {
        log.info("[${request.method}] ${request.remoteAddr} -> ${request.requestURI} : ${e.message}")
        throw e
    }

    log.info("[${request.method}] ${request.remoteAddr} -> ${request.requestURI} : ACC")
}

@Component
class AuthAnnotationInterceptor(
    val authService: AuthService
) : HandlerInterceptor {
    val log = LoggerFactory.getLogger(AuthAnnotationInterceptor::class.java)

    override fun preHandle(request: HttpServletRequest, response: HttpServletResponse, handler: Any): Boolean {
        if (handler !is HandlerMethod) {
            return true
        }
        // 判断是否具有忽略登录验证注解
        val isIgnoreAuth = handler.getMethodAnnotation(AuthIgnore::class.java)
        if (isIgnoreAuth != null) {
            return true
        }
        // 验证登录状态
        verification(
            request,
            handler.javaClass.getAnnotation(AuthLevel::class.java)?.level ?: UserType.USER,
            authService,
            log
        )

        return true
    }
}

@Component
class KDLookInterceptor(
    val authService: AuthService,
    val kdEditInterceptor: KDEditInterceptor,
) : HandlerInterceptor {
    val log = LoggerFactory.getLogger(KDLookInterceptor::class.java)

    override fun preHandle(request: HttpServletRequest, response: HttpServletResponse, handler: Any): Boolean {
        if (request.method == "GET") {
            verification(
                request,
                UserType.USER,
                authService,
                log
            )
        } else {
            // 这不是在查看，这是在编辑
            return kdEditInterceptor.preHandle(request, response, handler)
        }
        return true
    }
}

@Component
class KDEditInterceptor(
    val authService: AuthService
) : HandlerInterceptor {
    val log = LoggerFactory.getLogger(KDEditInterceptor::class.java)

    override fun preHandle(request: HttpServletRequest, response: HttpServletResponse, handler: Any): Boolean {
        verification(
            request,
            UserType.ADMIN,
            authService,
            log
        )

        return true
    }
}