package com.example.docterservice.Controller

import com.example.docterservice.Service.AuthService
import com.example.docterservice.Service.FileService
import com.example.docterservice.util.R
import org.springframework.web.bind.annotation.*
import org.springframework.web.multipart.MultipartFile
import java.util.*


/**
 * 文件附件相关接口
 */
@RestController
@RequestMapping("/file")
class FileController(
    val fileService: FileService,
    val authService: AuthService,
) {

    val allowedExtensions = setOf(
        "png",
        "jpg",
        "jpeg",
        "gif",
        "bmp",
        "svg",
        "webp",
    )

    /**
     * 上传文件
     *
     * 允许的文件类型是有限的：png, jpg, jpeg, gif, bmp, svg, webp
     *
     * 会返回文件的相对于Root的URL
     */
    @PostMapping("/", consumes = ["multipart/form-data"])
    fun uploadFile(
        @RequestParam file: MultipartFile,
        @RequestHeader("Authorization") token: String,
    ): R<String> {
        // 文件扩展名
        val extension = file.originalFilename?.substringAfterLast(".")?.lowercase(Locale.getDefault()) ?: ""

        if (!allowedExtensions.contains(extension)) {
            throw IllegalArgumentException("不支持的文件类型")
        }

        return R.success("/files/" + fileService.saveFile(file, extension, authService.verifyToken(token)))
    }


    /**
     * 删除文件
     */
    @DeleteMapping("/{fileName}")
    fun deleteFile(
        @PathVariable fileName: String,

        @RequestHeader("Authorization") token: String,
    ): R<String> {
        fileService.deleteFile(fileName, authService.verifyToken(token))
        return R.success("删除成功")
    }
}