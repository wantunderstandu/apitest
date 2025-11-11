package com.example.docterservice.Modal.DTO.request

import lombok.Data
import javax.validation.constraints.NotBlank

@Data
class AuthPasswordLoginDTO (
    @NotBlank(message = "账号不能为空")
    val account: String,
    @NotBlank(message = "密码不能为空")
    val password: String
)