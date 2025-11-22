package org.example.springdata.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.Calendar;
/**
*@Author：方德松
*@Package：org.example.springdata.controller
*@Project：LoginController
*@name：LoginController.java
*@Date：2024/12/5  11:30
*/
@Controller
public class LoginController {
    @GetMapping("/toLoginPage")

    public String toLoginPage(Model model){

        model.addAttribute("currentYear", Calendar.getInstance().get(Calendar.YEAR));
        return "login";

    }

//
//    }


}
