package com.example.docterservice.Service

import com.baomidou.mybatisplus.extension.plugins.pagination.Page
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl
import com.example.docterservice.Mapper.ShopcartMapper
import com.example.docterservice.Modal.DAO.Orders
import com.example.docterservice.Modal.DAO.Shopcart
import com.example.docterservice.Modal.DTO.request.OrdersNewDTO
import com.example.docterservice.Modal.DTO.request.ShopcartNewDTO
import com.example.docterservice.util.SystemError
import org.springframework.stereotype.Service
import java.util.*


@Service
class ShopcartService (

):ServiceImpl<ShopcartMapper, Shopcart>(){

    private fun verificationOwner( id: Int) {
        val shopcart = ktQuery()
            .eq(Shopcart::id, id)
            .one() ?: throw SystemError("该购物车不存在")
    }

    fun getShopcartItems( page: Long, size: Long): Page<Shopcart> {
        return ktQuery()
            .page(Page(page, size))
    }

    fun getShopcartItemByOwnerId(ownerId:Int, page: Long, size: Long): Page<Shopcart> {
        return ktQuery()
            .eq(Shopcart::ownerId, ownerId)
            .page(Page(page, size))
    }

    /**
     * 新增购物车***/
    fun CreateShopcart(dto: ShopcartNewDTO):Int{
        //判断是否存在shopId的信息，如果已经存在，就增加数量，如果不存在，就新增
        if(
            ktQuery()
               .eq(Shopcart::ownerId, dto.ownerId)
               .eq(Shopcart::shopId, dto.shopId)
               .one() != null
        ){
            val shopcart = ktQuery()
                .eq(Shopcart::ownerId, dto.ownerId)
                .eq(Shopcart::shopId, dto.shopId)
                .one() ?: throw SystemError("订单不存在")
            shopcart.number = shopcart.number!! + 1
            updateById(shopcart)
            return shopcart.id!!

        }else{
            val shopcart = Shopcart(
                null,
                ownerId = dto.ownerId,
                shopId = dto.shopId,
                number = 1
            )
            save(shopcart)
            return shopcart.id!!
        }

    }

    /**
     * 删除购物车***/
    fun deleteShopcartItem(id: Int) {
        verificationOwner(id)

        val shopcart = ktQuery()
            .eq(Shopcart::id, id)
            .one() ?: throw SystemError("该购物车不存在")

        ktUpdate()
            .eq(Shopcart::id, id)
            .remove()

    }

    /**
     * 增加数量**/
    fun addShopcartItem(id: Int) {
        val shopcart = ktQuery()
            .eq(Shopcart::id, id)
            .one() ?: throw SystemError("订单不存在")
        shopcart.number = shopcart.number!! + 1
        updateById(shopcart)
    }

    /**
     * 减少数量**/
    fun reduceShopcartItem(id: Int) {
        val shopcart = ktQuery()
            .eq(Shopcart::id, id)
            .one() ?: throw SystemError("订单不存在")
        if(shopcart.number!! > 1){
            shopcart.number = shopcart.number!! - 1
            updateById(shopcart)
        }else{
            deleteShopcartItem(id)
        }
    }
}