package com.example.docterservice.util

import com.example.docterservice.config.App
import com.example.docterservice.util.SpringContextUtil.Companion.getApplicationContext
import org.springframework.util.DigestUtils

object Encryption {
    fun encryptPassword(pwd: String): String {
        val salt = getApplicationContext()!!.getBean(App::class.java).password_salt
        return DigestUtils.md5DigestAsHex((pwd + salt).toByteArray())
    }
}