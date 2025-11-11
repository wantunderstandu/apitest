package com.example.docterservice.config
import jakarta.annotation.PostConstruct
import org.springframework.beans.factory.annotation.Value
import org.springframework.context.annotation.Configuration
import org.springframework.web.servlet.config.annotation.CorsRegistry
import org.springframework.web.servlet.config.annotation.InterceptorRegistry
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer
import java.io.File

@Configuration
class WebMvcConfig(
    val authInterceptor: AuthAnnotationInterceptor,
): WebMvcConfigurer {
    @Value("\${app.upload-folder: upload}")
    lateinit var uploadFolder: String

    override fun addCorsMappings(registry: CorsRegistry) {
        registry.addMapping("/**")
            .allowedHeaders("*")
            .allowedMethods("*")
            .maxAge(3600)
            .allowedOrigins("*")
    }

    override fun addInterceptors(registry: InterceptorRegistry) {
        // 添加拦截器，配置拦截地址
        registry.addInterceptor(authInterceptor).addPathPatterns(
            "/orders/**",
            "/users/**",
            "/shop/**",
            "/file/**",
            "/shopcart/**"
        )
    }

    override fun addResourceHandlers(registry: ResourceHandlerRegistry) {
        //判断文件夹是否存在，不存在则创建
        val file = File(uploadFolder)
        if (!file.exists()) {
            file.mkdirs()
        }
        registry.addResourceHandler("/files/*").addResourceLocations(
            "file:$uploadFolder/"
        )
    }

    @PostConstruct
    fun init() {
        // 创建上传文件的文件夹
        val file = File(uploadFolder)
        if (!file.exists()) {
            file.mkdirs()
        }
    }

}