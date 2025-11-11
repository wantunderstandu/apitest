package com.example.docterservice.Controller

import com.baomidou.mybatisplus.extension.plugins.pagination.Page
import com.example.docterservice.Modal.DAO.Orders
import com.example.docterservice.Modal.DAO.Shopcart
import com.example.docterservice.Modal.DTO.request.ShopcartNewDTO
import com.example.docterservice.Modal.DTO.response.OrdersItemInfoDTO
import com.example.docterservice.Modal.DTO.response.ShopcartIteminfoDTO
import com.example.docterservice.Service.ShopcartService
import com.example.docterservice.util.R
import com.example.docterservice.util.SystemError
import org.springframework.web.bind.annotation.*

/**
 * 订单相关接口
 */
@RestController
@RequestMapping("/shopcart")
class ShopcartController(
    val shopcartservice: ShopcartService,
    private val shopcartService: ShopcartService
) {
    /**
     * 添加购物车**/
    @PostMapping("/item")
    fun newItem(
        @RequestBody dto: ShopcartNewDTO,
        @RequestHeader("Authorization") token: String,
    ): R<String> {
        shopcartservice.CreateShopcart(dto)
        return R.success()
    }

    /**
     * 查询购物车**/
    @GetMapping("/items")
    fun listItems2(
        @RequestHeader("Authorization") token: String,
        @RequestParam page: Long,
        @RequestParam size: Long,
    ): R<Page<ShopcartIteminfoDTO>> {
        return R.success(
            shopcartservice.getShopcartItems( page, size).toDTO("")
        )
    }

    /**
     * 获取购物车的详细信息
     */
    @GetMapping("/item/{id}")
    fun getItem(
        @PathVariable id: Int,// 周边商品的ID
        @RequestHeader("Authorization") token: String,
    ): R<ShopcartIteminfoDTO> {
        val item = shopcartservice.getById(id) ?: throw SystemError("商品不存在")
        return R.success(
            item.toShopcartItemInfoDTO("")
        )
    }
    /**
     * 获取用户的购物车信息**/
    @GetMapping("/owneritem/{ownerId}")
    fun getownerItem(
        @PathVariable ownerId: Int,// 周边商品的ID
        @RequestHeader("Authorization") token: String,
        @RequestParam page: Long,
        @RequestParam size: Long,
    ): R<Page<ShopcartIteminfoDTO>> {
        return R.success(
            shopcartservice.getShopcartItemByOwnerId(ownerId, page, size).toDTO("")
        )
    }

    /**
     * 删除购物车**/
    @DeleteMapping("/item/{id}")
    fun deleteItem(
        @PathVariable id: Int,
        @RequestHeader("Authorization") token: String,
    ): R<String> {
        shopcartService.deleteShopcartItem(id)
        return R.success()
    }

    /**
     * 增加购物车**/
    @PostMapping("/itemadd/{id}")
    fun addItem(
        @PathVariable id: Int,
        @RequestHeader("Authorization") token: String,
    ): R<String> {
        shopcartservice.addShopcartItem(id)
        return R.success()
    }

    /**
     * 减少购物车**/
    @PostMapping("/itemreduce/{id}")
    fun reduceItem(
        @PathVariable id: Int,
        @RequestHeader("Authorization") token: String,
    ): R<String> {
        shopcartservice.reduceShopcartItem(id)
        return R.success()
    }
}

private fun Page<Shopcart>.toDTO(ownername: String): Page<ShopcartIteminfoDTO> {
    val page2 = Page<ShopcartIteminfoDTO>(this.current, this.size, this.total)

    page2.records = this.records.map {
        it.toShopcartItemInfoDTO(
            ""
        )
    }

    return page2
}