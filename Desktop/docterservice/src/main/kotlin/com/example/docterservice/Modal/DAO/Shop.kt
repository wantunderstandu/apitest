package com.example.docterservice.Modal.DAO

import com.baomidou.mybatisplus.annotation.IdType
import com.baomidou.mybatisplus.annotation.TableField
import com.baomidou.mybatisplus.annotation.TableId
import com.example.docterservice.Mapper.handler.ListToTextTypeHandler
import com.example.docterservice.Modal.DTO.response.ShopItemInfoDTO
import com.example.docterservice.util.Util
import lombok.Data
import org.apache.ibatis.type.JdbcType
import java.util.*
import javax.validation.constraints.Max
import javax.validation.constraints.NotBlank


@Data
class Shop(
    @TableId(type = IdType.AUTO)
    var id: Int?,

    @TableField(jdbcType = JdbcType.VARCHAR)
    var name: String,
    var price :Float,

    @TableField(jdbcType = JdbcType.VARCHAR)
    var images: String,

    @TableField(jdbcType = JdbcType.LONGVARCHAR)
    val info: String,

    @TableField(jdbcType = JdbcType.DATE)
    val createTime: Date
) {
    fun toShopItemInfoDTO(ownerName: String): ShopItemInfoDTO {
        return ShopItemInfoDTO(
            id!!,
            name,
            price,
            ListToTextTypeHandler.splitToList(images),
            info,
            Util.getTimeDayStrting(createTime)
        )
    }

}