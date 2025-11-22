package org.example.springdata.service.Impl;

import org.apache.ibatis.annotations.Param;
import org.example.springdata.Mapper.UserMapper;
import org.example.springdata.bean.Authority;
import org.example.springdata.bean.User;
import org.example.springdata.config.PasswordConfig;
import org.example.springdata.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Configuration;
import org.springframework.stereotype.Service;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/**
*@Author：方德松
*@Package：org.example.springdata.service.Impl
*@Project：UserServiceImpl
*@name：UserServiceImpl.java
*@Date：2024/12/5  11:31
*/
@Service
public class UserServiceImpl implements UserService {
   @Autowired
   private UserMapper userMapper;

   @Autowired
   private PasswordConfig passwordEncoder;
    @Override
    public String registerUser( String username,@Param("password1") String password, String email) {
        // 检查用户名是否存在
        if (userMapper.findByUsername(username) != null) {
            return "Username already exists";
        }

        // 检查邮箱是否已注册
        if (userMapper.findByEmail(email) != null) {
            return "Email already exists";
        }

        // 创建用户并保存到数据库
        User user = new User();
        user.setUsername(username);
        user.setPassword(password);
        user.setEmail(email);
        userMapper.registerUser(user);
        return "Registration successful";
    }

    @Override
    public User loginUser(String username, @Param("password1") String password) {
        User user = userMapper.findByUser(username,password);
        if(username==null||password==null){
            return null;
        }
        return user;
    }

    @Override
    public String insertAuthorityUser(User user) {
        // 加密密码
        user.setPassword(passwordEncoder.passwordEncoder().encode(user.getPassword()));

        // 设置默认权限（如果权限列表为空）
        if (user.getAuthorityList() == null || user.getAuthorityList().isEmpty()) {
            Authority defaultAuthority = new Authority("ROLE_COMMON");
            user.setAuthorityList(Collections.singletonList(defaultAuthority));
        }

        // 插入用户信息并获取生成的用户ID
        // 插入用户权限关联信息
        if(userMapper.insertUser(user)>=0&&userMapper.insertAuthorityUser(user)>=0){
            return "注册成功";
        }
        return "注册失败";
    }




//    public String findByEmail(String email) {
//        String email1 = userMapper.findByEmail(email);
//        if (email1==null){
//            return "该用户不存在";
//        }
//        return "Email does not exist";
//    }




}