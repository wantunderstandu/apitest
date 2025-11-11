package com.example.docterservice.Controller

import org.springframework.validation.annotation.Validated
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.RestController


@RestController
@Validated
class TestController(

) {
    @GetMapping("/test")
    fun test(): String {
        return "服务运行正常！"
    }

}