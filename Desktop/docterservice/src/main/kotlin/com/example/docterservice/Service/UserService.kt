package com.example.docterservice.Service

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl
import com.example.docterservice.Mapper.UserMapper
import com.example.docterservice.Modal.DAO.User
import com.example.docterservice.Modal.DEnum.UserType
import com.example.docterservice.Modal.DTO.request.UserUpdateDTO
import com.example.docterservice.util.Encryption
import com.example.docterservice.util.SystemError
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional


@Service
class UserService(

) : ServiceImpl<UserMapper, User>() {

    fun newUser(user: User): Int{
        save(user)
        return user.id!!
    }

    fun getUserById(id: Int): User?{
        return getById(id)
    }

    fun getUserByAccount(account: String): User?{
        return query().eq("account", account).one()
    }

    @Transactional()
    fun removeUser(user: User) {
        // 删除用户
        update().eq("id", user.id!!).remove()
    }

    @Transactional
    fun updateUser(id:Int,toUser: UserUpdateDTO){
        val update = update()
            .eq("id", id)
        var n = 0;
        if (toUser.name != null) {
            update.set("name", toUser.name)
            n++
        }
        if (toUser.type != null) {
            update.set("type", UserType.fromJsonValue(toUser.type))
            n++
        }
        if (toUser.account != null) {
            update.set("account", toUser.account)
            n++
        }

        if (toUser.password != null) {
            update.set("password", Encryption.encryptPassword(toUser.password!!))
            n++
        }
        if (n == 0) {
            throw SystemError("没有更新任何内容")
        }
        update.update()
    }

    fun getUserNameById(id: Int): String {
        return getUserById(id)?.name ?: "未知"
    }
}