package com.mumu.dao;

import com.mumu.pojo.User;

public interface UserDao {
    User selectByUserName(String username);

    void insert(String username, String password);

    void update(User user);
}

