package com.example.docterservice.Modal.DTO.request

import com.baomidou.mybatisplus.annotation.TableField
import com.example.docterservice.Mapper.TypeHandler.JsonbTypeHandler
import lombok.Data
import org.apache.ibatis.type.JdbcType


@Data
class OrdersNewDTO (
    val price: Float,
    val ownerid:Int,
    val details:List<OrdersItemDTO>
)