package com.example.docterservice.Controller

import com.example.docterservice.Modal.DTO.request.AuthPasswordLoginDTO
import com.example.docterservice.Modal.DTO.response.AuthLoginDTO
import com.example.docterservice.Modal.DTO.response.UserInfoDTO
import com.example.docterservice.Service.AuthService
import com.example.docterservice.config.annotation.AuthIgnore
import com.example.docterservice.util.R
import org.springframework.validation.annotation.Validated
import org.springframework.web.bind.annotation.*


/**
 * 登录认证相关接口
 */
@RestController
@RequestMapping("/auth")
@Validated
class AuthController(
    val authService: AuthService,
) {

    /**
     * 账号密码登录
     */
    @AuthIgnore
    @PostMapping("/login_password")
    fun loginPassword(
        @RequestBody body: AuthPasswordLoginDTO
    ): R<AuthLoginDTO> {
        return R.success(
            AuthLoginDTO(
                token=authService.login(body.account, body.password)
            )
        )
    }

    /**
     * 获取当前登录的用户信息
     */
    @GetMapping("/info")
    fun info(@RequestHeader("Authorization") token: String): R<UserInfoDTO> {
        return R.success(authService.verifyToken(token).toResponseUserInfoDTO())
    }


}