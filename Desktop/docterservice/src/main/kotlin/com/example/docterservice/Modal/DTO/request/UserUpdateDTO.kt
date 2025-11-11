package com.example.docterservice.Modal.DTO.request

import lombok.Data
import javax.validation.constraints.Max

@Data
class UserUpdateDTO (
    @Max(64)
    val name: String?=null,
    @Max(128)
    val type: String?=null,
    @Max(128)
    val password: String?=null,
    @Max(64)
    val account: String?=null,
)