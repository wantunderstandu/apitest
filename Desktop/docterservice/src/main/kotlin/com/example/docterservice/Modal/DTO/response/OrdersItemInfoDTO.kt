package com.example.docterservice.Modal.DTO.response

import com.example.docterservice.Modal.DTO.request.OrdersItemDTO
import lombok.Data


@Data
class OrdersItemInfoDTO (
    var id:Int,
    var price :Float,
    val createTime: String,
    var details:List<OrdersItemDTO>,
    var ownerId:Int,
    var status:Boolean,
    )