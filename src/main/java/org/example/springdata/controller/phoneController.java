package org.example.springdata.controller;

import org.example.springdata.Mapper.PCategoryMapper;
import org.example.springdata.bean.*;
import org.example.springdata.service.PhoneService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.RequestEntity;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContext;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * @Author：方德松
 * @Package：org.example.springdata.controller
 * @Project：Springdata
 * @name：phoneController
 * @Date：2024/12/20 16:56
 * @Filename：phoneController
 */

@RestController
@RequestMapping("/x-phone")
public class phoneController {


    @Autowired
    private PhoneService phoneService;

    @GetMapping("/series/{pcategory}")
    public List<PhoneSeri> getPhoneSeries(@PathVariable("pcategory") String pcategory) {
        List<pCategory> pCategoryList = phoneService.getPhoneSeriesByCategory(pcategory);
        for (pCategory pCategory : pCategoryList) {
            List<PhoneSeri> phoneSeriList = pCategory.getPhoneSeriList();
            return phoneSeriList;
        }
        return null;

    }


    @GetMapping("/series/list")
    public List<PhoneSeri> getPhoneInfo() {
        return phoneService.getPhoneInfo();
    }
    @RequestMapping("/buy/list")
    public List<buyinfo> getBuyInfo() {
        return phoneService.getBuyInfo();
    }

    @RequestMapping("/buy/purchase")
    public ResponseEntity<Map<String, Object>> purchasePhone(@RequestBody phoneBuy phoneBuy ){
        // 模拟成功响应
        Map<String, Object> response = new HashMap<>();
        SecurityContext context = SecurityContextHolder.getContext();
        Authentication authentication = context.getAuthentication();
//        UserDetails userDetails = (UserDetails) authentication.getPrincipal();
       String username = null;
//        phoneBuy.setUsername(username);
        if(authentication.getPrincipal() instanceof UserDetails){
            UserDetails userDetails = (UserDetails) authentication.getPrincipal();
            System.out.println("username1:"+userDetails.getUsername());
            if(userDetails.getUsername()==null){
                response.put("code",401);
                response.put("error","请先登录");
                return ResponseEntity.ok(response);
            }
        } else if (authentication.getPrincipal() instanceof String) {
            username= (String) authentication.getPrincipal();
            System.out.println("username2:"+username);
            if(username.equals("anonymousUser")){
                response.put("code",401);
                response.put("error","请先登录");
                return ResponseEntity.ok(response);
            }

        }
        phoneBuy.setUsername(username);
        boolean result = phoneService.purchasePhone(phoneBuy);
       if(result){
           response.put("code", 200);
           response.put("message", "购买成功");
           return  ResponseEntity.ok(response);
       }else {
           response.put("code", 400);
           response.put("message", "购买失败");
           return ResponseEntity.badRequest().body(response);
       }

}


    @RequestMapping("/shop/addShopInfo")
    public ResponseEntity<Map<String, Object>> addShopInfo(@RequestBody phoneShop phoneshop) {
        return phoneService.addShopInfo(phoneshop);
    }


    @GetMapping("/shop/getShopInfo")
    public List<phoneShop> getShopInfo() {
        return phoneService.getShopInfo();
    }


    @RequestMapping("/shop/deleteShopInfo")
    public ResponseEntity<Map<String, Object>> deleteShopInfo(@RequestBody phoneShop phoneshop) {
        return phoneService.deleteShopInfo(phoneshop);
    }


    @RequestMapping("/shop/deleteAllShopInfo")
    public ResponseEntity<Map<String, Object>> deleteAllShopInfo() {
        return phoneService.deleteAllShopInfo();
    }


}
