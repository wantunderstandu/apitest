package com.example.docterservice.util

import org.springframework.beans.BeansException
import org.springframework.context.ApplicationContext
import org.springframework.context.ApplicationContextAware
import org.springframework.stereotype.Component


@Component
class SpringContextUtil: ApplicationContextAware {
    /**
     * 实现ApplicationContextAware接口的回调方法，设置上下文环境
     */
    @Throws(BeansException::class)
    override fun setApplicationContext(applicationContext: ApplicationContext) {
        Companion.applicationContext = applicationContext
    }

    companion object {
        /**
         * Spring应用上下文环境
         */
        private var applicationContext: ApplicationContext? = null
        fun getApplicationContext(): ApplicationContext? {
            return applicationContext
        }

        /**
         * 获取对象 这里重写了bean方法，起主要作用
         */
        @Throws(BeansException::class)
        fun <T> getBean(type: Class<T>): T {
            return applicationContext!!.getBean(type)
        }
    }
}