package com.mumu.service.impl;

import com.mumu.dao.UserDao;
import com.mumu.pojo.User;
import com.mumu.service.UserService;
import com.mumu.utils.Md5Util;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class UserServiceImpl implements UserService {
    @Autowired
    private UserDao userDao;

    @Override
    public User getByUserName(String username) {
        return userDao.selectByUserName(username);
    }

    @Override
    public void register(String username, String password) {
        String md5String = Md5Util.getMD5String(password);
        userDao.insert(username, md5String);
    }

    @Override
    public void update(User user) {
        user.setUpdateTime(LocalDateTime.now());
        userDao.update(user);
    }
}
