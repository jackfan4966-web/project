package org.example.springdata.controller;

import org.apache.ibatis.annotations.Param;
import org.example.springdata.bean.PhoneSeri;
import org.example.springdata.service.PhoneService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * @Author：方德松
 * @Package：org.example.springdata.controller
 * @Project：Springdata
 * @name：PhonePageController
 * @Date：2024/12/21 19:51
 * @Filename：PhonePageController
 */
@Controller
@RequestMapping("/phone")
public class PhonePageController {
    @Autowired
    private PhoneService phoneService;

    @GetMapping("/phone")
    public String getPhoneSeries(){
        return "phoneSeries";
    }
    @GetMapping("/series/ViV74")
    public String getViVoSeries()
    {
        return "ViVo_V74";
    }
    @GetMapping("/buy/ViV74")
    public String getViVoBuy()
    {
        return "ViVo_V74_Buy";
    }
    @GetMapping("/series/ViX100")
    public String getViVoSeries2()
    {
        return "ViVo_V100";
    }
    @GetMapping("/buy/ViX100")
    public String getViVoBuy2()
    {
        return "ViVo_X100_Buy";
    }
    @GetMapping("/series/ViX200")
    public String getViVoSeries3()
    {
        return "phoneDetail";
    }
    @GetMapping("/buy/ViX200")
    public String getViVoBuy3()
    {
        return "ViVo_X200_Buy";
    }
    @GetMapping("/series/ViY29")
    public String getViVoSeries4()
    {
        return "ViVo_ViY29";
    }
    @GetMapping("/buy/ViY29")
    public String getViVoBuy4()
    {
        return "ViVo_Y29_Buy";
    }


    @GetMapping("/bought")
    public String getBought()
    {
        return "phoneBought";
    }
    @GetMapping("/phoneParam")
    public String getPhoneParam()
    {
        return "phoneParameter";
    }
    @GetMapping("/details")
    public String getDetails()
    {
        return "phoneDetail";
    }

    @GetMapping("/shop/shopping")
    public String getShopping()
    {
        return "phoneShopping";
    }



    @RequestMapping("/community/publish")
    public String getPublish()
    {
        return "fileupload";
    }
    @RequestMapping("/community/official")
    public String getOfficial()
    {
        return "Community";
    }


    //处理搜索并返回搜索结果
    @GetMapping("/phone/phoneName")
    public ResponseEntity<Map<String,Object>> getPhoneList(@Param("sname") String sname)
    {
        Map<String,Object> map = new HashMap<>();

        List<String> phoneNameList = phoneService.getPhoneName(sname);
        if(phoneNameList!=null){
            map.put("code","200");
            map.put("data",phoneNameList);
        }
        return ResponseEntity.ok(map);
    }



    //实时处理模糊查询
    @GetMapping("/phone/phoneNameMenu")
    @ResponseBody
    public ResponseEntity<Map<String,Object>> getPhoneName(@Param("sname") String sname)
    {
        Map<String,Object> map = new HashMap<>();
        if(phoneService.getPhoneName(sname)!=null){
            List<String> phoneName = phoneService.getPhoneName(sname);
            map.put("code","200");
            map.put("data",phoneName);
        }
        return ResponseEntity.ok(map);
    }

    @GetMapping("/phone/phoneInfoByName")
    public ResponseEntity<Map<String,Object>> getPhoneInfoByName(@Param("sname") String sname)
    {

       return phoneService.getPhoneInfoByName(sname);
    }

}
