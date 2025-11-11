package com.example.docterservice.Modal.DTO.response

import lombok.Data
import javax.validation.constraints.NotBlank


@Data
class UserInfoDTO(
    @NotBlank
    var id:Int,
    @NotBlank
    val name:String,


    /**
     * 用户类型，可能的值：
     *  - user：普通用户
     *  - admin：管理员
     */
    @NotBlank
    var type:String,

    val account:String? = null,
) {
}