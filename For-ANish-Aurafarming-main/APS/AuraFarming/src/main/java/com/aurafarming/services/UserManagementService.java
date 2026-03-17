package com.aurafarming.services;

import com.aurafarming.dao.UserDao;
import com.aurafarming.model.enums.Role;
import com.aurafarming.model.nouns.UserAccount;
import com.aurafarming.util.AuditLogger;
import com.aurafarming.util.HashUtil;
import com.aurafarming.util.ValidationUtil;

import java.util.List;

public class UserManagementService {
    private final UserDao userDao = new UserDao();

    public List<UserAccount> allUsers() {
        return userDao.findAll();
    }

    public void createUser(String username, String plainPassword, Role role, String linkedFarmerId) {
        if (!SessionContext.isAdmin()) {
            throw new IllegalStateException("Only Admin can manage officers/admin users.");
        }
        if (ValidationUtil.isBlank(username) || ValidationUtil.isBlank(plainPassword)) {
            throw new IllegalArgumentException("Username and password are required.");
        }
        if (userDao.findById(username).isPresent()) {
            throw new IllegalArgumentException("Username already exists.");
        }
        userDao.save(new UserAccount(username, HashUtil.sha256(plainPassword), role, linkedFarmerId));
        AuditLogger.getInstance().log(SessionContext.getUsername(), "Created user " + username + " with role " + role);
    }
}
