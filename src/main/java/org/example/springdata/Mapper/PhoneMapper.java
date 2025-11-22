package org.example.springdata.Mapper;

import org.apache.ibatis.annotations.*;
import org.apache.ibatis.type.JdbcType;
import org.example.springdata.bean.PhoneSeri;
import org.example.springdata.bean.Storage;
import org.example.springdata.bean.phoneColor;
import org.example.springdata.bean.phoneParam;

import java.lang.reflect.Type;
import java.util.List;

/**
 * @Author：方德松
 * @Package：org.example.springdata.Mapper
 * @Project：Springdata
 * @name：PhoneMapper
 * @Date：2024/12/20 17:18
 * @Filename：PhoneMapper
 */
@Mapper
public interface PhoneMapper {




    @Select("select * from phoneseries")
    List<PhoneSeri> getPhoneSeries();
    @Select("SELECT img, sname,url FROM phoneseries WHERE sid = #{sid}")
    @Results({
            @Result(property = "img", column = "img"),
            @Result(property = "sname", column = "sname"),
            @Result(property = "url", column = "url")
    })
    List<PhoneSeri> getPhoneSeriesBySid(@Param("sid") Integer sid);


    @Select("SELECT a.img,a.sname,b.storage,d.color,c.cpu " +
            "FROM phoneseries a " +
            "INNER JOIN storage b ON a.psid = b.psid " +
            "INNER JOIN phoneparam c ON a.paraid = c.id " +
            "INNER JOIN phonecolor d ON c.color = d.id ")
    @Results({
            @Result(property = "img", column ="img"), // 添加此行
            @Result(property = "sname", column = "sname"),
            @Result(property = "storage", column = "storage",javaType = Integer.class),
             @Result(property = "color", column = "color",javaType =String.class,jdbcType = JdbcType.VARCHAR),
            @Result(property = "cpu", column = "cpu",javaType = String.class, jdbcType = JdbcType.VARCHAR)
    })
    List<PhoneSeri> getPhoneInfo();

    @Select("select sname from phoneseries where sname like  CONCAT('%', #{sname}, '%')")
    List<String> getPhoneName(@Param("sname") String sname);



    @Select("SELECT a.id,a.img,a.sname,b.storage,d.color,c.cpu " +
            "FROM phoneseries a " +
            "INNER JOIN storage b ON a.psid = b.psid " +
            "INNER JOIN phoneparam c ON a.paraid = c.id " +
            "INNER JOIN phonecolor d ON c.color = d.id "+"WHERE a.sname=#{sname}")
    @Results({
            @Result(property = "img", column ="img"), // 添加此行
            @Result(property = "sname", column = "sname"),
            @Result(property = "storage", column = "storage",javaType = Integer.class),
            @Result(property = "color", column = "color",javaType =String.class,jdbcType = JdbcType.VARCHAR),
            @Result(property = "cpu", column = "cpu",javaType = String.class, jdbcType = JdbcType.VARCHAR)
    })
    List<PhoneSeri> getPhoneInfoByName(@Param("sname") String sname);




}
