package com.example.docterservice.Modal.DEnum

import com.baomidou.mybatisplus.annotation.EnumValue
import com.example.docterservice.util.SystemError
import com.fasterxml.jackson.annotation.JsonCreator
import com.fasterxml.jackson.annotation.JsonValue


// mybatis-plus枚举类型

enum class UserType(
    @EnumValue
    val dbValue: Int,
    @JsonValue
    val jsonValue: String,
    val level: Int
) {
    USER(0, "user", 0),
    ADMIN(1, "admin", 10),

    ;

    companion object {
        @JsonCreator
        fun fromJsonValue(jsonValue: String): UserType {
            return jsonmap[jsonValue] ?: throw SystemError("无效的用户类型")
        }
    }

    init {
        jsonmap[jsonValue] = this
    }
}

val jsonmap = HashMap<String, UserType>()