package org.example.springdata.bean;

/**
 * @Author：方德松
 * @Package：org.example.springdata.bean
 * @Project：Springdata
 * @name：phoneParm
 * @Date：2024/12/22 13:45
 * @Filename：phoneParm
 */
public class phoneParam {
    Integer id;
    Integer price;
    String protime;
    String cpu;
    String battery;
    String resolution;
    Integer color;
    private  phoneType type;

    public phoneColor getColors() {
        return colors;
    }

    public void setColors(phoneColor colors) {
        this.colors = colors;
    }

    public phoneType getType() {
        return type;
    }

    public void setType(phoneType type) {
        this.type = type;
    }

    private phoneColor colors;

    public Integer getTypestor() {
        return typestor;
    }

    public void setTypestor(Integer typestor) {
        this.typestor = typestor;
    }

    public Integer getColor() {
        return color;
    }

    public void setColor(Integer color) {
        this.color = color;
    }

    public String getResolution() {
        return resolution;
    }

    public void setResolution(String resolution) {
        this.resolution = resolution;
    }

    public String getBattery() {
        return battery;
    }

    public void setBattery(String battery) {
        this.battery = battery;
    }

    public String getCpu() {
        return cpu;
    }

    public void setCpu(String cpu) {
        this.cpu = cpu;
    }

    public String getProtime() {
        return protime;
    }

    public void setProtime(String protime) {
        this.protime = protime;
    }

    public Integer getPrice() {
        return price;
    }

    public void setPrice(Integer price) {
        this.price = price;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    Integer typestor;
}
