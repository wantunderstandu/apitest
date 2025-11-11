package com.example.docterservice.Service

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl
import com.example.docterservice.Mapper.UploadedFileMapper
import com.example.docterservice.Modal.DAO.UploadedFile
import com.example.docterservice.Modal.DAO.User
import com.example.docterservice.Modal.DEnum.UserType
import com.example.docterservice.config.WebMvcConfig
import com.example.docterservice.util.SystemError
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional
import org.springframework.web.multipart.MultipartFile
import java.util.*
import kotlin.io.path.Path


@Service
class FileService(
    private val webMvcConfig: WebMvcConfig
) : ServiceImpl<UploadedFileMapper, UploadedFile>() {
    @Transactional
    fun saveFile(file: MultipartFile, type: String, user: User): String {
        val filename = "${UUID.randomUUID().toString()}.$type"

        val dao = UploadedFile(
            null,
            user.id!!,
            Date(),
            filename,
        )
        save(dao)

        file.transferTo(Path(webMvcConfig.uploadFolder, filename))
        return filename
    }

    fun deleteFile(filename: String, user: User) {
        val filedao = ktQuery()
            .eq(UploadedFile::fileName, filename)
            .one() ?: throw SystemError("文件不存在")

        if (filedao.id != user.id && user.type != UserType.ADMIN) {
            throw SystemError("无权限删除文件")
        }

        val file = Path(webMvcConfig.uploadFolder, filename).toFile()
        if (file.exists()) {
            file.delete()
        }
        removeById(filedao.id)
    }

}