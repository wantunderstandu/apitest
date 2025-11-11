package com.example.docterservice.Service

import com.baomidou.mybatisplus.extension.kotlin.KtQueryChainWrapper
import com.baomidou.mybatisplus.extension.kotlin.KtUpdateChainWrapper
import com.baomidou.mybatisplus.extension.plugins.pagination.Page
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl
import com.example.docterservice.Mapper.ShopMapper
import com.example.docterservice.Mapper.handler.ListToTextTypeHandler
import com.example.docterservice.Modal.DAO.Shop
import com.example.docterservice.Modal.DTO.request.ShopNewDTO
import com.example.docterservice.Modal.DTO.request.ShopUpdateDTO
import com.example.docterservice.util.SystemError
import org.springframework.stereotype.Service
import java.util.*

@Service
class ShopService(

) : ServiceImpl<ShopMapper, Shop>() {


    fun createShopItem(dto: ShopNewDTO): Int {
        val shop = Shop(
            null,
            dto.name,
            dto.price,
            ListToTextTypeHandler.joinToString(dto.images),
            dto.info,
            Date()
        )

        save(shop)
        return shop.id!!
    }

    private fun verificationOwner(id: Int) {
        val shop = ktQuery()
            .eq(Shop::id, id)
            .one() ?: throw SystemError("商品不存在")
    }


    fun updateShopItem( id: Int, dto: ShopUpdateDTO) {
        verificationOwner( id)

        val shop = ktQuery()
            .eq(Shop::id, id)
            .one() ?: throw SystemError("商品不存在")

        ktUpdate()
            .eq(Shop::id, id)
            .set(dto.name != null, Shop::name, dto.name)
            .set(dto.price != null, Shop::price, dto.price)
            .set(dto.images != null, Shop::images, ListToTextTypeHandler.joinToString(dto.images ?: listOf()))
            .set(dto.info != null, Shop::info, dto.info)
            .update()
    }


    fun deleteShopItem( id: Int) {
        verificationOwner( id)

        val shop = ktQuery()
            .eq(Shop::id, id)
            .one() ?: throw SystemError("商品不存在")

        ktUpdate()
            .eq(Shop::id, id)
            .remove()
    }

    fun getShopItems( page: Long, size: Long): Page<Shop> {
        return ktQuery()
            .page(Page(page, size))
    }

}