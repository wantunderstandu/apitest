package com.example.docterservice.Modal.DTO.request

import com.fasterxml.jackson.annotation.JsonCreator
import com.fasterxml.jackson.annotation.JsonProperty
import lombok.Data

@Data
data class OrdersItemDTO @JsonCreator constructor(
    @JsonProperty("id") val id: Int,
    @JsonProperty("name") val name: String,
    @JsonProperty("price") val price: Double,
    @JsonProperty("number") val number: Long,
    @JsonProperty("totalPrice") val totalPrice: Double
)