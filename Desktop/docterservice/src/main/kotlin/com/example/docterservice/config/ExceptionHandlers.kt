package com.example.docterservice.config

import com.auth0.jwt.exceptions.JWTVerificationException
import com.example.docterservice.util.R
import com.example.docterservice.util.SystemError
import com.fasterxml.jackson.databind.exc.InvalidDefinitionException
import org.slf4j.LoggerFactory
import org.springframework.http.converter.HttpMessageNotReadableException
import org.springframework.http.converter.HttpMessageNotWritableException
import org.springframework.web.HttpRequestMethodNotSupportedException
import org.springframework.web.bind.MissingRequestHeaderException
import org.springframework.web.bind.annotation.ExceptionHandler
import org.springframework.web.bind.annotation.RestControllerAdvice
import org.springframework.web.servlet.resource.NoResourceFoundException


@RestControllerAdvice
class ExceptionHandlers {
    val log = LoggerFactory.getLogger(this::class.java)

    @ExceptionHandler()
    fun handleException(e: Exception): R<String> {
        log.error("未处理异常", e)
        return R.fail("发生意料之外的错误，请联系管理员")
    }

    @ExceptionHandler(SystemError::class)
    fun handleSystemError(e: SystemError): R<String> {
        return R.fail(e.message ?: "未知错误，请联系管理员")
    }

    @ExceptionHandler(NoResourceFoundException::class)
    fun handleNoResourceFoundException(e: NoResourceFoundException): R<String> {
        return R.fail("无法找到所请求的资源")
    }

    @ExceptionHandler(HttpMessageNotReadableException::class)
    fun handleHttpMessageNotReadableException(e: HttpMessageNotReadableException): R<String> {
        return R.fail("请求体解析失败")
    }

    @ExceptionHandler(HttpRequestMethodNotSupportedException::class)
    fun handleHttpRequestMethodNotSupportedException(e: HttpRequestMethodNotSupportedException): R<String> {
        return R.fail("不支持的请求方法")
    }

    @ExceptionHandler(JWTVerificationException::class)
    fun handleHttpRequestMethodNotSupportedException(e: JWTVerificationException): R<String> {
        return R.fail("登录失效，请重新登录")
    }
    @ExceptionHandler(MissingRequestHeaderException::class)
    fun handleHttpRequestMethodNotSupportedException(e: MissingRequestHeaderException): R<String> {
        return R.fail("无效的登录信息")
    }

    @ExceptionHandler(HttpMessageNotWritableException::class)
    fun handleHttpMessageNotWritableException(e: HttpMessageNotWritableException): R<String> {
        return R.fail("响应体序列化失败")
    }

    @ExceptionHandler(InvalidDefinitionException::class)
    fun handleInvalidDefinitionException(e: InvalidDefinitionException): R<String> {
        e.printStackTrace()
        println(e.message)
        println(e)
        return R.fail("远端服务器的响应解析失败")
    }
}