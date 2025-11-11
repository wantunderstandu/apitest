package com.example.docterservice.Service

import com.baomidou.mybatisplus.extension.plugins.pagination.Page
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl
import com.example.docterservice.Mapper.OrdersMapper
import com.example.docterservice.Modal.DAO.Orders
import com.example.docterservice.Modal.DTO.request.OrdersNewDTO
import com.example.docterservice.util.SystemError
import org.springframework.stereotype.Service
import java.util.*


@Service
class OrdersService(

) :ServiceImpl<OrdersMapper, Orders>() {
    private fun verificationOwner( id: Int) {
        val orders = ktQuery()
            .eq(Orders::id, id)
            .one() ?: throw SystemError("订单不存在")
    }
    /**
     * 查找订单**/
    fun getbyId(id: Int): Int {
        return (
                ktQuery()
                    .eq(Orders::id, id)
                    .one() ?: throw SystemError("商品不存在")
                ).id!!
    }

    fun getOrderItems( page: Long, size: Long): Page<Orders> {
        return ktQuery()
            .page(Page(page, size))
    }

    /**
     * 新增订单**/
    fun CreateOder(dto:OrdersNewDTO):Int{
        val oder = Orders(
            null,
            dto.price,
            Date(),
            dto.details,
            dto.ownerid,
            false
        )
        save(oder)
        return oder.id!!
    }

    /**
     * 修改订单**/
    fun updatepassorder(id:Int){
        val oder = ktQuery()
            .eq(Orders::id, id)
            .one() ?: throw SystemError("订单不存在")
        oder.status = true
        updateById(oder)
    }

    fun updatefailorder(id:Int){
        val oder = ktQuery()
            .eq(Orders::id, id)
            .one() ?: throw SystemError("订单不存在")
        oder.status = false
        updateById(oder)
    }
    /**
     * 删除订单***/
    fun deleteOrderItem(id: Int) {
        verificationOwner(id)

        val order = ktQuery()
            .eq(Orders::id, id)
            .one() ?: throw SystemError("订单不存在")

        ktUpdate()
            .eq(Orders::id, id)
            .remove()

    }

}