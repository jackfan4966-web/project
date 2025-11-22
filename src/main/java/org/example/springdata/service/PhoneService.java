package org.example.springdata.service;

import org.apache.ibatis.annotations.Param;
import org.example.springdata.bean.*;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;
import java.util.Map;

/**
 * @Author：方德松
 * @Package：org.example.springdata.service
 * @Project：Springdata
 * @name：phoneService
 * @Date：2024/12/20 17:14
 * @Filename：phoneService
 */
public interface PhoneService {


    public List<PhoneSeri> getPhoneSeries();


    public List<pCategory> getPhoneSeriesByCategory(String pcategory);


    List<PhoneSeri> getPhoneInfo();
    List<buyinfo> getBuyInfo();
    boolean purchasePhone(@RequestParam phoneBuy phonebuy);

    ResponseEntity<Map<String, Object>> addShopInfo(phoneShop phoneshop);


    List<phoneShop> getShopInfo();

    ResponseEntity<Map<String, Object>> deleteShopInfo(phoneShop phoneshop);

    ResponseEntity<Map<String, Object>> deleteAllShopInfo();


    List<String> getPhoneName(String sname);
    ResponseEntity<Map<String, Object>> getPhoneInfoByName(@Param("sname") String sname);




}
