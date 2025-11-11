package com.example.docterservice.Modal.DAO

import com.baomidou.mybatisplus.annotation.IdType
import com.baomidou.mybatisplus.annotation.TableField
import com.baomidou.mybatisplus.annotation.TableId
import com.baomidou.mybatisplus.annotation.TableName
import com.example.docterservice.Mapper.handler.ListToTextTypeHandler
import com.example.docterservice.Modal.DTO.response.ShopItemInfoDTO
import com.example.docterservice.Modal.DTO.response.ShopcartIteminfoDTO
import com.example.docterservice.util.Util
import lombok.Data
import org.apache.ibatis.type.JdbcType


@Data
@TableName(autoResultMap = true)
class Shopcart(
    @TableId(type = IdType.AUTO)
    var id: Int?,

    @TableField(jdbcType = JdbcType.INTEGER)
    var ownerId: Int?,

    @TableField(jdbcType = JdbcType.INTEGER)
    var number:Int?,

    @TableField(jdbcType = JdbcType.INTEGER)
    var shopId:Int?,
) {
    constructor() : this(null, null, null,null)

    fun toShopcartItemInfoDTO(ownerName: String): ShopcartIteminfoDTO {
        return ShopcartIteminfoDTO(
            id = this.id!!,
            ownerId = this.ownerId!!,
            number = this.number!!,
            shopId = this.shopId!!,
        )
    }

}