package org.example.springdata.bean;

/**
 * @Author：方德松
 * @Package：org.example.springdata.bean
 * @Project：Springdata
 * @name：User_Authority
 * @Date：2024/12/16 12:33
 * @Filename：User_Authority
 */
public class User_Authority {
    Integer id;
    private User user;

    public Authority getAuthority() {
        return authority;
    }

    public void setAuthority(Authority authority) {
        this.authority = authority;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    private Authority authority;




    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }






}
