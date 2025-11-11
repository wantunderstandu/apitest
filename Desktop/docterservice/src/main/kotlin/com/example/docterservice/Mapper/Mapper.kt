package com.example.docterservice.Mapper

import com.baomidou.mybatisplus.core.mapper.BaseMapper
import com.example.docterservice.Modal.DAO.*
import org.apache.ibatis.annotations.Mapper


@Mapper
interface UserMapper : BaseMapper<User>

@Mapper
interface UploadedFileMapper : BaseMapper<UploadedFile>

@Mapper
interface ShopMapper : BaseMapper<Shop>

@Mapper
interface OrdersMapper : BaseMapper<Orders>

@Mapper
interface ShopcartMapper : BaseMapper<Shopcart>