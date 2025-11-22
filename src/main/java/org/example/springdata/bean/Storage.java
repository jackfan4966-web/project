package org.example.springdata.bean;

/**
 * @Author：方德松
 * @Package：org.example.springdata.bean
 * @Project：Springdata
 * @name：Storage
 * @Date：2024/12/22 13:45
 * @Filename：Storage
 */
public class Storage {
    public Integer getPsid() {
        return psid;
    }

    public void setPsid(Integer psid) {
        this.psid = psid;
    }

    private Integer psid;


    public Integer getStorage() {
        return storage;
    }

    public void setStorage(Integer storage) {
        this.storage = storage;
    }

    private Integer storage;
}
