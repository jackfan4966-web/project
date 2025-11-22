package org.example.springdata.service;

import org.example.springdata.bean.User;

public interface UserService {
    public String registerUser(String username, String password, String email);
    public User loginUser(String username, String password);
    public String insertAuthorityUser(User user);


}
