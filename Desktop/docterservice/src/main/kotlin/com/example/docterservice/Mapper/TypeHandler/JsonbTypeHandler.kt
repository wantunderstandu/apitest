package com.example.docterservice.Mapper.TypeHandler

import com.baomidou.mybatisplus.extension.handlers.AbstractJsonTypeHandler
import com.fasterxml.jackson.core.type.TypeReference
import com.fasterxml.jackson.databind.ObjectMapper
import com.fasterxml.jackson.module.kotlin.jsonMapper
import org.apache.ibatis.type.BaseTypeHandler
import org.apache.ibatis.type.JdbcType
import org.apache.ibatis.type.MappedJdbcTypes
import org.apache.ibatis.type.MappedTypes
import java.lang.reflect.Field
import java.sql.CallableStatement
import java.sql.PreparedStatement
import java.sql.ResultSet
import java.sql.SQLException

@MappedTypes(Object::class) // 指定Java类型为Object，可以处理任何Java对象
@MappedJdbcTypes(JdbcType.VARCHAR) // 指定JDBC类型为VARCHAR
class JsonbTypeHandler<T>(private val clazz: Class<T>) : BaseTypeHandler<T>() {
    val mapper = ObjectMapper()
    override fun setNonNullParameter(ps: PreparedStatement?, i: Int, parameter: T, jdbcType: JdbcType?) {
        ps?.setString(i, toJson(parameter))
    }

    override fun getNullableResult(rs: ResultSet?, columnName: String?): T {
        return parse(rs?.getString(columnName))
    }

    override fun getNullableResult(rs: ResultSet?, columnIndex: Int): T {
        return parse(rs?.getString(columnIndex))
    }

    override fun getNullableResult(cs: CallableStatement?, columnIndex: Int): T {
        return parse(cs?.getString(columnIndex))
    }
     fun parse(jsondata: String?): T {
        return mapper.readValue(jsondata,clazz)
    }

     fun toJson(obj: T): String {
        return mapper.writeValueAsString(obj)
    }

}