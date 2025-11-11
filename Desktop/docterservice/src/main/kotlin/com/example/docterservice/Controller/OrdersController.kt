package com.example.docterservice.Controller

import com.baomidou.mybatisplus.extension.plugins.pagination.Page
import com.example.docterservice.Modal.DAO.Orders
import com.example.docterservice.Modal.DTO.request.OrdersNewDTO
import com.example.docterservice.Modal.DTO.response.OrdersItemInfoDTO
import com.example.docterservice.Service.OrdersService
import com.example.docterservice.util.R
import com.example.docterservice.util.SystemError
import org.springframework.web.bind.annotation.*


/**
 * 订单相关接口
 */
@RestController
@RequestMapping("/orders")
class OrdersController(
    val orderService: OrdersService
) {
    /**
     * 添加订单**/
    @PostMapping("/item")
    fun newItem(
        @RequestBody dto: OrdersNewDTO,
        @RequestHeader("Authorization") token: String,
    ): R<String> {
        orderService.CreateOder(dto)
        return R.success()
    }

    /**
     * 查询订单**/
    @GetMapping("/items")
    fun listItems2(
        @RequestHeader("Authorization") token: String,
        @RequestParam page: Long,
        @RequestParam size: Long,
    ): R<Page<OrdersItemInfoDTO>> {
        return R.success(
            orderService.getOrderItems( page, size).toDTO("")
        )
    }

    /**
     * 获取周边商品的详细信息
     */
    @GetMapping("/item/{id}")
    fun getItem(
        @PathVariable id: Int,// 周边商品的ID
        @RequestHeader("Authorization") token: String,
    ): R<OrdersItemInfoDTO> {
        val item = orderService.getById(id) ?: throw SystemError("商品不存在")
        return R.success(
            item.toOrdersItemInfoDTO()
        )
    }

    /**
     * 删除订单**/
    @DeleteMapping("/item/{id}")
    fun deleteItem(
        @PathVariable id: Int,
        @RequestHeader("Authorization") token: String,
    ): R<String> {
        orderService.deleteOrderItem(id)
        return R.success()
    }

    /**
     * 批准订单**/
    @PostMapping("/itempass/{id}")
    fun updatepassItem(
        @PathVariable id: Int,
        @RequestHeader("Authorization") token: String,
    ): R<String> {
        orderService.updatepassorder( id)
        return R.success()
    }

    /**
     * 拒绝订单**/
    @PostMapping("/itemfail/{id}")
    fun updatefailItem(
        @PathVariable id: Int,
        @RequestHeader("Authorization") token: String,
    ): R<String> {
        orderService.updatefailorder( id)
        return R.success()
    }
}
private fun Page<Orders>.toDTO(ownername: String): Page<OrdersItemInfoDTO> {
    val page2 = Page<OrdersItemInfoDTO>(this.current, this.size, this.total)

    page2.records = this.records.map {
        it.toOrdersItemInfoDTO(

        )
    }

    return page2
}