package org.example.springdata.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.authority.AuthorityUtils;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import java.security.Principal;
import java.util.HashMap;
import java.util.Map;

/**
 * @Author：方德松
 * @Package：org.example.springdata.controller
 * @Project：Springdata
 * @name：FileController
 * @Date：2024/12/16 9:39
 * @Filename：FileController
 */


@RestController
public class userInfoController {
    @GetMapping("/api/user/userinfo")
    public ResponseEntity<Map<String ,Object>> getCurrentUser(Principal principal,Model model) {
        if (principal == null) {
           return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }

        UserDetails userDetails = (UserDetails) ((Authentication) principal).getPrincipal();

        Map<String, Object> userInfo = new HashMap<>();
        userInfo.put("username", userDetails.getUsername());
        userInfo.put("role", AuthorityUtils.authorityListToSet(userDetails.getAuthorities()));
        userInfo.put("msg", "登录成功");
//        userInfo.put("code", HttpStatus.OK.value());

        // 如果有更多用户信息需要返回，可以继续添加到Map中
        // userInfo.put("email", ((CustomUserDetails) userDetails).getEmail());

        return new ResponseEntity< >(userInfo, HttpStatus.OK);
    }
}