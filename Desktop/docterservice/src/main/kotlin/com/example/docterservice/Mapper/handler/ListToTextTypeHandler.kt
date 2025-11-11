package com.example.docterservice.Mapper.handler

import org.apache.ibatis.type.JdbcType
import org.apache.ibatis.type.MappedJdbcTypes
import org.apache.ibatis.type.MappedTypes
import org.apache.ibatis.type.TypeHandler
import java.sql.CallableStatement
import java.sql.PreparedStatement
import java.sql.ResultSet
import java.sql.SQLException


@MappedJdbcTypes(JdbcType.LONGVARCHAR)
@MappedTypes(List::class)
class ListToTextTypeHandler: TypeHandler<List<String>> {
    @Throws(SQLException::class)
    override fun setParameter(
        preparedStatement: PreparedStatement,
        i: Int,
        strings: List<String>,
        jdbcType: JdbcType?
    ) {
        val sb = StringBuffer()
        for (j in strings.indices) {
            if (j == strings.size - 1) {
                sb.append(strings[j])
            } else {
                sb.append(strings[j]).append(",")
            }
        }
        preparedStatement.setString(i, sb.toString())
    }

    @Throws(SQLException::class)
    override fun getResult(resultSet: ResultSet, s: String): List<String> {
        val resultString = resultSet.getString(s)
        return splitToList(resultString)
    }

    @Throws(SQLException::class)
    override fun getResult(resultSet: ResultSet, i: Int): List<String> {
        val resultString = resultSet.getString(i)
        return splitToList(resultString)
    }

    @Throws(SQLException::class)
    override fun getResult(callableStatement: CallableStatement, i: Int): List<String> {
        val resultString = callableStatement.getString(i)
        return splitToList(resultString)
    }

    companion object {
        fun splitToList(str: String?): List<String> {
            return if (str == null) {
                emptyList()
            } else {
                str.split(",".toRegex()).dropLastWhile { it.isEmpty() }
            }
        }

        fun joinToString(list: List<String>): String {
            val sb = StringBuffer()
            for (i in list.indices) {
                if (i == list.size - 1) {
                    sb.append(list[i])
                } else {
                    sb.append(list[i]).append(",")
                }
            }
            return sb.toString()
        }
    }
}