package com.example.docterservice.Modal.DTO.request

import lombok.Data
import javax.validation.constraints.Max
import javax.validation.constraints.NotBlank

@Data
class UserCreateDTO (
    @NotBlank(message = "用户名不能为空")
    val name: String,
    @NotBlank(message = "类型不能为空")
    val type: String,

    @NotBlank(message = "密码不能为空")
    @Max(128)
    var password: String,

    @NotBlank
    @Max(64)
    var account: String,
)