package org.example.springdata.bean;

/**
 * @Author：方德松
 * @Package：org.example.springdata.bean
 * @Project：Springdata
 * @name：phoneColor
 * @Date：2024/12/22 13:48
 * @Filename：phoneColor
 */
public class phoneColor {
    Integer id;

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    String color;


}
