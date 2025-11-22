package org.example.springdata.bean;

import org.springframework.stereotype.Component;
import org.springframework.validation.annotation.Validated;

import java.util.List;

/**
*@Author：方德松
*@Package：org.example.springdata.bean
*@Project：User
*@name：User.java
*@Date：2024/12/5  11:30
*/

@Component
@Validated
public class User {
    private Integer uid;
    private String username;
    private String password;
    private String email;
    private Integer aid;
    public Authority getAuthority() {
        return authority;
    }
    public void setAuthority(Authority authority) {
        this.authority = authority;
    }

    private  Authority authority;

    public List<Authority> getAuthorityList() {
        return authorityList;
    }

    public void setAuthorityList(List<Authority> authorityList) {
        this.authorityList = authorityList;
    }


    private List<Authority> authorityList;
    public User() {
    }

    public Integer getId() {
        return uid;
    }

    public void setId(Integer uid) {
        this.uid = uid;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getCreate() {
        return create;
    }

    public void setCreate(String create) {
        this.create = create;
    }

    public Integer getValid() {
        return valid;
    }

    public void setValid(Integer valid) {
        this.valid = valid;
    }



    public User(Integer id, String username, String password, String email, String create, Integer valid) {
        this.uid = id;
        this.username = username;
        this.password = password;
        this.email = email;
        this.create = create;
        this.valid = valid;
    }

    private String create;
    private Integer valid;

}
