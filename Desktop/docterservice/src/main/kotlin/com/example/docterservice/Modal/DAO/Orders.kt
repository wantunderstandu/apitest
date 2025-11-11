package com.example.docterservice.Modal.DAO

import com.baomidou.mybatisplus.annotation.IdType
import com.baomidou.mybatisplus.annotation.TableField
import com.baomidou.mybatisplus.annotation.TableId
import com.baomidou.mybatisplus.annotation.TableName
import com.baomidou.mybatisplus.extension.handlers.Fastjson2TypeHandler
import com.baomidou.mybatisplus.extension.handlers.JacksonTypeHandler
import com.example.docterservice.Mapper.TypeHandler.JsonbTypeHandler
import com.example.docterservice.Modal.DTO.request.OrdersItemDTO
import com.example.docterservice.Modal.DTO.response.OrdersItemInfoDTO
import com.example.docterservice.util.Util
import lombok.Data
import org.apache.ibatis.type.JdbcType
import java.util.*


@Data
@TableName(autoResultMap = true)
class Orders(
    @TableId(type = IdType.AUTO)
    var id: Int?,

    @TableField(jdbcType = JdbcType.FLOAT)
    var price: Float?,

    @TableField(jdbcType = JdbcType.DATE)
    val createTime: Date,

//    @TableField(jdbcType = JdbcType.VARCHAR,typeHandler = JsonbTypeHandler::class)
    @TableField(typeHandler = JacksonTypeHandler ::class)
    var details: List<OrdersItemDTO>?,

    @TableField(jdbcType = JdbcType.INTEGER)
    var ownerId: Int?,

    @TableField(jdbcType = JdbcType.BOOLEAN)
    var status:Boolean? = false
) {
    constructor(): this(null,null,Date(),null,null){

    }


    fun toOrdersItemInfoDTO(): OrdersItemInfoDTO {
        return OrdersItemInfoDTO(
            id = id!!,
            price = price!!,
            Util.getTimeDayStrting(createTime),
            details = details!!,
            ownerId = ownerId!!,
            status = status!!
        )
    }
}
