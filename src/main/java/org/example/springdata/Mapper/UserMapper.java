package org.example.springdata.Mapper;

import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;
import org.example.springdata.bean.User;
/**
*@Author：方德松
*@Package：org.example.springdata.Mapper
*@Project：UserMapper
*@name：UserMapper.java
*@Date：2024/12/5  11:31
*/
@Mapper
public interface UserMapper {
    void registerUser(User user);

    User findByUsername(String username);

    User findByEmail(String email);

    User findByUser(String username, String password);

     Integer insertAuthorityUser(User user);
     Integer insertUser(User user);

}
