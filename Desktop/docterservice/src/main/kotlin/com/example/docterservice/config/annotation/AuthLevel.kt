package com.example.docterservice.config.annotation

import com.example.docterservice.Modal.DEnum.UserType

@Target(AnnotationTarget.FUNCTION)
@Retention(AnnotationRetention.RUNTIME)
annotation class AuthLevel(
    val level: UserType = UserType.USER
)
