package com.example.docterservice.Modal.DAO

import com.baomidou.mybatisplus.annotation.IdType
import com.baomidou.mybatisplus.annotation.TableId
import com.baomidou.mybatisplus.annotation.TableName
import java.util.*

@TableName("file")
class UploadedFile(
    @TableId(type = IdType.AUTO)
    var id: Int?,
    var uploadUserId: Int,
    var uploadTime: Date,
    var fileName: String,
)
