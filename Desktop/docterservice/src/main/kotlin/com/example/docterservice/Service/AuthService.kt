package com.example.docterservice.Service

import com.auth0.jwt.JWT
import com.auth0.jwt.algorithms.Algorithm
import com.example.docterservice.Modal.DAO.User
import com.example.docterservice.config.App
import com.example.docterservice.util.Encryption
import com.example.docterservice.util.SystemError
import org.springframework.stereotype.Service
import java.util.*


@Service
class AuthService(
    val app: App,
    val userService: UserService,
) {
    fun createToken(user: User): String {
        val expireDate = Date(System.currentTimeMillis() + app.jwt_expiration * 1000)
        val map: MutableMap<String, Any> = HashMap()
        map["alg"] = "HS256"
        map["typ"] = "JWT"
        val token: String = JWT.create()
            .withHeader(map)

            .withClaim("id", user.id)

            .withExpiresAt(expireDate)
            .withIssuedAt(Date())
            .sign(Algorithm.HMAC256(app.jwt_secret)) //SECRET加密

        return token
    }

    fun login(access: String, password: String):String{
        val user = userService.getUserByAccount(access) ?: throw SystemError("用户不存在")
        if (user.password != Encryption.encryptPassword(password)) {
            throw SystemError("密码错误")
        }
        return createToken(user)
    }

    fun verifyToken(token: String): User {
        val verifier = JWT.require(Algorithm.HMAC256(app.jwt_secret)).build()
        val decoded = verifier.verify(token)
        val id = decoded.getClaim("id").asInt()
        return userService.getUserById(id) ?: throw SystemError("查询已登录用户信息失败")
    }

}