package com.example.docterservice.Modal.DAO

import com.baomidou.mybatisplus.annotation.IdType
import com.baomidou.mybatisplus.annotation.TableField
import com.baomidou.mybatisplus.annotation.TableId
import com.example.docterservice.Modal.DEnum.UserType
import com.example.docterservice.Modal.DTO.request.UserCreateDTO
import com.example.docterservice.Modal.DTO.response.UserInfoDTO
import com.example.docterservice.util.Encryption
import lombok.Data
import org.apache.ibatis.type.JdbcType
import javax.validation.constraints.Max
import javax.validation.constraints.NotBlank


@Data
class User (
    @TableId(type = IdType.AUTO)
    var id:Int?,

    @NotBlank
    var type: UserType,

    @Max(128)
    @TableField(jdbcType = JdbcType.VARCHAR)
    var name:String,

    @TableField(jdbcType = JdbcType.VARCHAR)
    var password:String?,

    @TableField(jdbcType = JdbcType.VARCHAR)
    var account:String?,
){

    constructor(
        name:String,
        account: String?,
        password: String?,
        type: UserType,
    ):this(
        null,
        type,
        name,
        password,
        account,
    )

    fun toResponseUserInfoDTO(): UserInfoDTO {
        return UserInfoDTO(
            id = id!!,
            name = name,
            type = type.jsonValue,
            account = account,
        )
    }

    companion object {
        fun fromRequestUserCreateDTO(dto: UserCreateDTO): User {
            return User(
                null,
                UserType.fromJsonValue(dto.type),
                dto.name,
                Encryption.encryptPassword(dto.password),
                dto.account,
            )
        }
    }



}