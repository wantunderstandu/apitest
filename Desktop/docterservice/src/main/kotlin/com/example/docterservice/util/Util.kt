package com.example.docterservice.util

import java.text.SimpleDateFormat
import java.util.*

object Util {
    /**
     * 将Date转化为"yyyy-MM-dd HH"格式的字符串
     */
    fun getTimeDayStrting(date: Date): String {
        return SimpleDateFormat("yyyy-MM-dd HH").format(date)
    }
}