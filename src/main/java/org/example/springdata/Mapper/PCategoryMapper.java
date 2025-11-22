package org.example.springdata.Mapper;

import org.apache.ibatis.annotations.*;
import org.example.springdata.bean.PhoneSeri;
import org.example.springdata.bean.pCategory;

import java.util.List;

/**
 * @Author：方德松
 * @Package：org.example.springdata.Mapper
 * @Project：Springdata
 * @name：PCategoryMapper
 * @Date：2024/12/20 19:22
 * @Filename：PCategoryMapper
 */
@Mapper
public interface PCategoryMapper {
    @Select("select sid from pcategory where pcategory = #{pcategory}")
    @Results({@Result(column = "sid", property = "sid"),
            @Result(property = "phoneSeriList",
                    column = "sid",
                    javaType = List.class,
                    many = @Many(select = "org.example.springdata.Mapper.PhoneMapper.getPhoneSeriesBySid")
            )
    })
    List<pCategory> getCategoryWithPhone(@Param("pcategory") String pcategory);
}
