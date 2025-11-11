package com.example.docterservice.Controller

import com.baomidou.mybatisplus.extension.plugins.pagination.Page
import com.example.docterservice.Modal.DAO.Shop
import com.example.docterservice.Modal.DTO.request.ShopNewDTO
import com.example.docterservice.Modal.DTO.request.ShopUpdateDTO
import com.example.docterservice.Modal.DTO.response.ShopItemInfoDTO
import com.example.docterservice.Service.ShopService
import com.example.docterservice.util.R
import com.example.docterservice.util.SystemError
import org.springframework.web.bind.annotation.*


/**
 * 周边商品相关接口
 */
@RestController
@RequestMapping("/shop")
class ShopController (
    val shopService: ShopService,
) {
    /**
     * 添加周边商品
     */
    @PostMapping("/item")
    fun newItem(
        @RequestBody dto: ShopNewDTO,
        @RequestHeader("Authorization") token: String,
    ): R<String> {
        shopService.createShopItem(dto)
        return R.success()
    }

    /**
     * 更新周边商品
     */
    @PostMapping("/item/{id}")
    fun updateItem(
        @PathVariable id: Int,
        @RequestBody dto: ShopUpdateDTO,
        @RequestHeader("Authorization") token: String,
    ): R<String> {
        shopService.updateShopItem( id, dto)

        return R.success()
    }

    /**
     * 删除周边商品
     */
    @DeleteMapping("/item/{id}")
    fun deleteItem(
        @PathVariable id: Int,
        @RequestHeader("Authorization") token: String,
    ): R<String> {
        shopService.deleteShopItem(id)
        return R.success()
    }

    /**
     * 获取周边商品列表
     */
    @GetMapping("/items")
    fun listItems2(
        @RequestHeader("Authorization") token: String,
        @RequestParam page: Long,
        @RequestParam size: Long,
    ): R<Page<ShopItemInfoDTO>> {
        return R.success(
            shopService.getShopItems( page, size).toDTO("")
        )
    }

    /**
     * 获取周边商品的详细信息
     */
    @GetMapping("/item/{id}")
    fun getItem(
        @PathVariable id: Int,// 周边商品的ID
        @RequestHeader("Authorization") token: String,
    ): R<ShopItemInfoDTO> {
        val item = shopService.getById(id) ?: throw SystemError("商品不存在")
        return R.success(
            item.toShopItemInfoDTO("")
        )
    }

}
private fun Page<Shop>.toDTO(ownername: String): Page<ShopItemInfoDTO> {
    val page2 = Page<ShopItemInfoDTO>(this.current, this.size, this.total)

    page2.records = this.records.map {
        it.toShopItemInfoDTO(
            ownername,
        )
    }

    return page2
}

