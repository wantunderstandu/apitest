package com.example.docterservice.Modal.DTO.response

import lombok.Data


@Data
class ShopcartIteminfoDTO (
    var id:Int,
    var ownerId:Int,
    var number:Int,
    var shopId:Int,
)