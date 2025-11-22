package org.example.springdata.bean;

import java.util.List;

/**
 * @Author：方德松
 * @Package：org.example.springdata.bean
 * @Project：Springdata
 * @name：pcategory
 * @Date：2024/12/20 19:20
 * @Filename：pcategory
 */

public class pCategory {
    public Integer getSid() {
        return sid;
    }

    public void setSid(Integer sid) {
        this.sid = sid;
    }

    Integer sid;

    public String getSlug() {
        return slug;
    }

    public void setSlug(String slug) {
        this.slug = slug;
    }

    String slug;


    public String getPcategory() {
        return pcategory;
    }

    public void setPcategory(String pcategory) {
        this.pcategory = pcategory;
    }

    String pcategory;

    public List<PhoneSeri> getPhoneSeriList() {
        return phoneSeriList;
    }

    public void setPhoneSeriList(List<PhoneSeri> phoneSeriList) {
        this.phoneSeriList = phoneSeriList;
    }

    List<PhoneSeri> phoneSeriList;

    @Override
    public String toString() {
        return "pcategory{" +"category:"+pcategory+
                '}';
    }
}
