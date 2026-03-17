package com.aurafarming.services;

import com.aurafarming.dao.UserDao;
import com.aurafarming.model.nouns.UserAccount;
import com.aurafarming.util.HashUtil;

import java.util.Optional;

public class AuthService {
    private final UserDao userDao = new UserDao();

    public Optional<UserAccount> login(String username, String password) {
        String hashed = HashUtil.sha256(password);
        return userDao.findById(username).filter(user -> user.getPasswordHash().equals(hashed));
    }
}
