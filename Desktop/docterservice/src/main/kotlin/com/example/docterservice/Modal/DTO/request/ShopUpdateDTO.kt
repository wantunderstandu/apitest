package com.example.docterservice.Modal.DTO.request

import lombok.Data

@Data
class ShopUpdateDTO(
    val name: String? = null,
    val price: Float? = null,
    val images: List<String>? = null,
    val info: String? = null,
)