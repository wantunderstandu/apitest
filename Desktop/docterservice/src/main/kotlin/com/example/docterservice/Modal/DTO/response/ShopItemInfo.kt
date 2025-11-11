package com.example.docterservice.Modal.DTO.response

import lombok.Data



@Data
class ShopItemInfoDTO(
    val id: Int,
    val name: String,
    val price: Float,
    val images: List<String>,
    val info: String,
    val createTime: String
)