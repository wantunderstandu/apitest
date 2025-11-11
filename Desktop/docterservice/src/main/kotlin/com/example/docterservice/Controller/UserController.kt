package com.example.docterservice.Controller

import com.baomidou.mybatisplus.extension.plugins.pagination.Page
import com.example.docterservice.Modal.DAO.User
import com.example.docterservice.Modal.DEnum.UserType
import com.example.docterservice.Modal.DTO.request.UserCreateDTO
import com.example.docterservice.Modal.DTO.request.UserUpdateDTO
import com.example.docterservice.Modal.DTO.response.UserInfoDTO
import com.example.docterservice.Service.AuthService
import com.example.docterservice.Service.UserService
import com.example.docterservice.config.annotation.AuthLevel
import com.example.docterservice.util.R
import com.example.docterservice.util.SystemError
import org.springframework.validation.annotation.Validated
import org.springframework.web.bind.annotation.*
import javax.validation.constraints.NotBlank


@RestController
@RequestMapping("/users")
@Validated
class UserController (
    val userService: UserService,
    val authService: AuthService,
){

    /**
     * 获取用户信息
     */
    @GetMapping("/edit/{id}")
    @AuthLevel(UserType.ADMIN)
    fun getUserById(
        @PathVariable id: Int,
        @RequestHeader("Authorization") token: String
    ): R<UserInfoDTO> {
        //MustBeAdmin(token)
        val user = userService.getUserById(id) ?: throw SystemError("用户不存在")

        return R.success(user.toResponseUserInfoDTO())
    }

    /**
     * 删除单个用户
     */
    @DeleteMapping("/edit/{id}")
    @AuthLevel(UserType.ADMIN)
    fun deleteUserById(
        @PathVariable id: Int,
        @RequestHeader("Authorization") token: String
    ): R<String> {
//        MustBeAdmin
        val user = userService.getById(id) ?: throw SystemError("用户不存在")

        userService.removeUser(user)
        return R.success("删除成功")
    }

    /**
     * 修改一个用户
     *
     * 只传入要修改的字段，不变的字段不传
     */
    @PutMapping("/edit/{id}")
    @AuthLevel(UserType.ADMIN)
    fun updateUserById(
        @PathVariable id: Int,
        @RequestHeader("Authorization") token: String,
        @RequestBody user: UserUpdateDTO
    ): R<String> {
//        MustBeAdmin(token)

        userService.updateUser(id, user)
        return R.success("更新成功")
    }

    /**
     * 创建新用户
     */
    @PostMapping("/edit")
    @AuthLevel(UserType.ADMIN)
    fun addUser(
        @RequestHeader("Authorization") token: String,
        @RequestBody userdto: UserCreateDTO
    ): R<UserInfoDTO> {
//        MustBeAdmin(token)

        val user = User.fromRequestUserCreateDTO(userdto)
        userService.newUser(user)
        return R.success(user.toResponseUserInfoDTO())
    }

    /**
     * 获取用户列表
     */
    @GetMapping("/list")
    @AuthLevel(UserType.ADMIN)
    fun getUserList(
        @RequestParam("page") @NotBlank page: Long,
        @RequestParam("size") @NotBlank size: Long,
        /**
         * 用户类型过滤器
         *
         * 不传不过滤（不是传空字符串）
         */
        @RequestParam("type") type: String?,
        @RequestHeader("Authorization") token: String
    ): R<Page<UserInfoDTO>> {
//        MustBeAdmin(token)

        val query = userService.query()
        if (type != null) {
            query.eq("type", UserType.fromJsonValue(type))
        }

        val page1 = query.page(
            Page(page, size)
        )

        val page2 = Page<UserInfoDTO>(page1.current, page1.size, page1.total)

        page2.records = page1.records.map { it.toResponseUserInfoDTO() }

        return R.success(page2)
    }
}