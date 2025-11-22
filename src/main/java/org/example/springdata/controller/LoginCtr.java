package org.example.springdata.controller;

import org.example.springdata.bean.User;
import org.example.springdata.config.PasswordConfig;
import org.example.springdata.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import javax.servlet.http.HttpSession;
import java.util.Calendar;
/**
*@Author：方德松
*@Package：org.example.springdata.controller
*@Project：LoginCtr
*@name：LoginCtr.java
*@Date：2024/12/5  11:30
*/
@Controller
public class LoginCtr {
    @Autowired
    private UserService userService;
    @Autowired
    private BCryptPasswordEncoder encoder;
    @RequestMapping("/register")
    public String register(User user, Model model, HttpSession session) {
        String result = userService.insertAuthorityUser(user);
        session.setAttribute("user", user);
        model.addAttribute("username", user.getUsername());
        model.addAttribute("result", result);
        model.addAttribute("currentYear", Calendar.getInstance().get(Calendar.YEAR));
        return "redirect:/toLoginPage";
    }
//    @PostMapping("/Login")
//    public String login(@RequestParam String username, @RequestParam String password, HttpSession session) {
//
//        User user = userService.loginUser(username, password);
//        if (user != null) {
//            // 用户验证成功，将用户存入 session
//            session.setAttribute("user", user);
//            return "major"; // 登录成功后重定向到 profile 页面
//        } else {
//            return "404"; // 登录失败，重定向到登录页面并显示错误信息
//        }




    public String register1( String username, String password,  String email) {
        String encodedPassword = encoder.encode(password);

        System.out.println("encodedPassword = " + encodedPassword);
        String result = userService.registerUser(username, encodedPassword, email);
        return result;
    }
    public String login1(String username, String password) {
        String encodedPassword = encoder.encode(password);
        System.out.println(encodedPassword);
        User user = userService.loginUser(username,encodedPassword);

        if (user != null) {
            // 用户验证成功，将用户存入 session
            return "登陆失败"; // 登录成功后重定向到 profile 页面
        } else {
            return "登陆成功"; // 登录失败，重定向到登录页面并显示错误信息
        }
    }


}
