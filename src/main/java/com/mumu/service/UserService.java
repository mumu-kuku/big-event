package com.mumu.service;

import com.mumu.pojo.User;
import jakarta.validation.constraints.Pattern;

public interface UserService {
    User getByUserName(String username);
    void register(String username, String password);

    void update(User user);
}
