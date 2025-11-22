package org.example.springdata.Mapper;

import org.apache.ibatis.annotations.*;
import org.example.springdata.bean.buyinfo;
import org.example.springdata.bean.phoneBuy;
import org.example.springdata.bean.phoneShop;

import java.util.List;

/**
*@Author：方德松
*@Package：org.example.springdata.Mapper
*@Project：Springdata
*@name：PhoneBuyMapper
*@Date：2024/12/23  18:46
*@Filename：PhoneBuyMapper
*/
@Mapper
public interface PhoneBuyMapper {
    @Select("SELECT e.sname,a.color, b.typestor, c.present " +
            "FROM buyinfo d " +
            "INNER JOIN phonecolor a ON d.colorid = a.id " +
            "INNER JOIN phonetype b ON d.typeid = b.id " +
            "INNER JOIN present c ON d.preid = c.preid "+
            "INNER JOIN  phoneseries e ON d.perid=e.id")
    @Results({
            @Result(column = "sname", property = "sname", javaType = String.class),
            @Result(column = "color", property = "color", javaType = String.class),
            @Result(column = "typestor", property = "typestor",javaType = String.class),
            @Result(column = "present", property = "present", javaType = String.class)
    })
    public List<buyinfo> getBuyInfo();



    @Select("SELECT storage from `storage`  where perid=(select id from phoneseries where sname=#{pname})")
    Integer  getStorage(@Param("pname") String pname);



    @Update("UPDATE storage SET storage=storage-#{pnumber} WHERE perid=(select id from phoneseries where sname=#{pname})")
    int updateStorage(@Param("pname") String pname,@Param("pnumber") Integer pnumber);


    @Insert("INSERT INTO phonebuy(pimg,pname,pcolor,pversion,pgifts,pnumber,pprice,username,buytime) VALUES(#{pimg},#{pname},#{pcolor},#{pversion},#{pgifts},#{pnumber},#{pprice},#{username},#{buytime})")
    @Options(useGeneratedKeys = true, keyProperty = "id")
    int addBuyInfo(phoneBuy phonebuy);

    @Insert("INSERT INTO phoneshop(pimg,pname,pcolor,pversion,pgifts,pnumber,pprice) VALUES(#{pimg},#{pname},#{pcolor},#{pversion},#{pgifts},#{pnumber},#{pprice})")
    Integer addShopInfo(phoneShop phoneshop);



    @Select("select pname,pimg,pprice,pnumber,pgifts,pversion,pcolor from phoneshop")
    List<phoneShop> getShopInfo();



    @Delete("DELETE  FROM phoneshop WHERE pname=#{pname} and pversion=#{pversion} and pcolor=#{pcolor}")
    int deleteShopInfo(phoneShop phoneshop);



    @Delete("DELETE  FROM phoneshop")
    int deleteAll();





}
