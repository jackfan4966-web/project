package org.example.springdata.bean;

import lombok.Getter;
import lombok.Setter;

/**
 * @Author：方德松
 * @Package：org.example.springdata.bean
 * @Project：Springdata
 * @name：phoneShop
 * @Date：2024/12/22 13:49
 * @Filename：phoneShop
 */
public class phoneShop {

    @Setter
    @Getter
    private Integer shopid;
    @Setter
    @Getter
    private String pimg;
    @Setter
    @Getter
    private String pname;
    @Setter
    @Getter
    private String pcolor;
    @Setter
    @Getter
    private String pversion;
    @Setter
    @Getter
    private String pgifts;
    @Setter
    @Getter
    private Integer pnumber;
    @Setter
    @Getter
    private Integer pprice;
}
