package com.example.docterservice.Modal.DTO.request

import lombok.Data


@Data
class ShopNewDTO (
    val name: String,
    val price: Float,
    val images: List<String>,
    val info: String,
)