package com.example.docterservice.config

import lombok.Data
import org.springframework.boot.context.properties.ConfigurationProperties
import org.springframework.boot.context.properties.EnableConfigurationProperties
import org.springframework.stereotype.Component

@ConfigurationProperties(prefix = "app")
@Component
@EnableConfigurationProperties
@Data
class App {
    var jwt_expiration: Int = 0
    lateinit var jwt_secret: String
    lateinit var password_salt: String
}