package com.example.docterservice.util

import lombok.Data
import org.jetbrains.annotations.NotNull

@Data
class R<T>(
    @NotNull
    val succeed: Boolean,
    val data: T? = null,
    val message: String? = null,
){
    companion object {
        fun <T> success(data: T): R<T> = R(true, data)
        fun <T> fail(message: String): R<T> = R(false, message = message)

        fun success(): R<String> {
            return R.success("成功")
        }
    }
}