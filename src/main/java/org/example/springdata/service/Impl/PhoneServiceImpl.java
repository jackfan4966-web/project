package org.example.springdata.service.Impl;

import org.apache.ibatis.annotations.Param;
import org.example.springdata.Mapper.PCategoryMapper;
import org.example.springdata.Mapper.PhoneBuyMapper;
import org.example.springdata.Mapper.PhoneMapper;
import org.example.springdata.bean.*;
import org.example.springdata.service.PhoneService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContext;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;

import javax.transaction.Transactional;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * @Author：方德松
 * @Package：org.example.springdata.service.Impl
 * @Project：Springdata
 * @name：phoneServiceImpl
 * @Date：2024/12/20 17:16
 * @Filename：phoneServiceImpl
 */
@Service
public class PhoneServiceImpl implements PhoneService {
    @Autowired
    private PhoneMapper phoneMapper;
    @Autowired
    private PCategoryMapper PCategoryMapper;
    @Autowired
    private PhoneBuyMapper phoneBuyMapper;

    @Override
    public List<PhoneSeri> getPhoneSeries() {
        return Collections.emptyList();
    }

    public List<pCategory> getPhoneSeriesByCategory(String pcategory) {
        return PCategoryMapper.getCategoryWithPhone(pcategory);
    }

    @Override
    public List<PhoneSeri> getPhoneInfo() {
        return phoneMapper.getPhoneInfo();
    }
    public  List<buyinfo> getBuyInfo(){
        return phoneBuyMapper.getBuyInfo();
    }


    @Transactional
    public boolean purchasePhone(@RequestParam phoneBuy phonebuy) {
        // 查询库存
        Integer currentStock = phoneBuyMapper.getStorage(phonebuy.getPname());

        if (currentStock == null || currentStock < phonebuy.getPnumber()) {
            return false;
        }

        try {
            // 更新库存
            phoneBuyMapper.updateStorage(phonebuy.getPname(), phonebuy.getPnumber());
            // 插入订单记录
            phoneBuyMapper.addBuyInfo(phonebuy);
            return true;
        } catch (Exception e) {
            // 捕获异常并回滚事务
            throw new RuntimeException("购买失败: " + e.getMessage());
        }
    }

    @Override
    public ResponseEntity<Map<String, Object>> addShopInfo(@RequestBody phoneShop phoneshop) {
        Map<String, Object> result = new HashMap<>();
        SecurityContext context = SecurityContextHolder.getContext();
        Authentication authentication = context.getAuthentication();
//        UserDetails userDetails = (UserDetails) authentication.getPrincipal();
//        String username = userDetails.getUsername();
        if(authentication.getPrincipal() instanceof UserDetails){
            UserDetails userDetails = (UserDetails) authentication.getPrincipal();
            System.out.println("username1:"+userDetails.getUsername());
            if(userDetails.getUsername()==null){
                result.put("code","400");
                result.put("error","请先登录");
                return ResponseEntity.ok(result);
            }
        } else if (authentication.getPrincipal() instanceof String) {
            String username= (String) authentication.getPrincipal();
            System.out.println("username2:"+username);
            if(username.equals("anonymousUser")){
                result.put("code","400");
                result.put("error","请先登录");
                return ResponseEntity.ok(result);
            }

        }

        if(phoneBuyMapper.addShopInfo(phoneshop)>0){
            result.put("code","200");
            result.put("success","添加成功");
            return ResponseEntity.ok(result);
        }
        result.put("code","401");
        result.put("error","添加失败");
        return ResponseEntity.ok(result);









    }

    @Override
    public List<phoneShop> getShopInfo() {
        return phoneBuyMapper.getShopInfo();
    }

    @Override
    public ResponseEntity<Map<String, Object>> deleteShopInfo(@RequestBody phoneShop phoneshop) {
        Map<String, Object> result = new HashMap<>();
        if(phoneBuyMapper.deleteShopInfo(phoneshop)>0){
            result.put("code","200");
            return ResponseEntity.ok(result);
        }
        result.put("code","401");
        return ResponseEntity.ok(result);
    }

    @Override
    public ResponseEntity<Map<String, Object>> deleteAllShopInfo() {
        Map<String, Object> result = new HashMap<>();
        if(phoneBuyMapper.deleteAll()>0){
            result.put("code","200");
            return ResponseEntity.ok(result);
        }
        result.put("code","401");
        return ResponseEntity.ok(result);
    }

    @Override
    public List<String> getPhoneName(@Param("sname") String sname) {
        return phoneMapper.getPhoneName(sname);
    }

    @Override
    public ResponseEntity<Map<String, Object>> getPhoneInfoByName(String sname) {
        Map<String, Object> result = new HashMap<>();
        if(phoneMapper.getPhoneInfoByName(sname)!=null){
            List<PhoneSeri> phoneSeriList = phoneMapper.getPhoneInfoByName(sname);
            result.put("code","200");
            result.put("data",phoneSeriList);
            return ResponseEntity.ok(result);
        }
        result.put("code","401");
        return ResponseEntity.ok(result);
    }


}
