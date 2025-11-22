package org.example.springdata.bean;

import lombok.Getter;
import lombok.Setter;

/**
 * @Author：方德松
 * @Package：org.example.springdata.bean
 * @Project：Springdata
 * @name：phoneSeri
 * @Date：2024/12/20 17:07
 * @Filename：phoneSeri
 */
public class PhoneSeri {


    //表示当前手机系列所属分类
    @Setter
    @Getter
    private pCategory pcategory;
    @Setter
    @Getter
    private Integer id;
    @Setter
    @Getter
    private String img;
    @Setter
    @Getter
    private String sname;

    @Setter
    @Getter
    private Integer storage;

    @Setter
    @Getter
    private String url;

    @Getter
    @Setter
    private Integer sid;

//    public phoneParam getPhoneParam() {
//        return phoneParam;
//    }
//
//    public void setPhoneParam(phoneParam phoneParam) {
//        this.phoneParam = phoneParam;
//    }
//
//
//    private  phoneParam phoneParam;

    @Setter
    @Getter
    private String color;
    @Setter
    @Getter
    private String cpu;



    @Override
    public String toString() {
        return "PhoneSeri{" +
                "img='" + img + '\'' +
                ", sname='" + sname + '\'' +
                ",url="+url+'\'' +",storage="+storage+'\''+",color="+color+'\''+",cpu="+cpu+'\''+
                '}';
    }
}
