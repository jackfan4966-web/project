package org.example.springdata.bean;

import java.util.List;

/**
 * @Author：方德松
 * @Package：org.example.springdata.bean
 * @Project：Springdata
 * @name：authority
 * @Date：2024/12/16 12:32
 * @Filename：authority
 */
public class Authority {

    Integer aid;

    public Authority(String Authority) {
        this.authority = Authority;
    }

    public List<User> getUserList() {
        return userList;
    }

    public void setUserList(List<User> userList) {
        this.userList = userList;
    }

    private List<User> userList;

    public String getAuthority() {
        return authority;
    }

    public void setAuthority(String authority) {
        this.authority = authority;
    }

    public Integer getAid() {
        return aid;
    }

    public void setAid(Integer aid) {
        this.aid = aid;
    }

    String authority;
}
