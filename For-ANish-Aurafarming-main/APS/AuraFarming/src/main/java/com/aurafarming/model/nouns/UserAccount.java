package com.aurafarming.model.nouns;

import com.aurafarming.model.enums.Role;

import java.io.Serializable;

public class UserAccount implements Serializable {
    private String username;
    private String passwordHash;
    private Role role;
    private String linkedFarmerId;

    public UserAccount() {
    }

    public UserAccount(String username, String passwordHash, Role role, String linkedFarmerId) {
        this.username = username;
        this.passwordHash = passwordHash;
        this.role = role;
        this.linkedFarmerId = linkedFarmerId;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPasswordHash() {
        return passwordHash;
    }

    public void setPasswordHash(String passwordHash) {
        this.passwordHash = passwordHash;
    }

    public Role getRole() {
        return role;
    }

    public void setRole(Role role) {
        this.role = role;
    }

    public String getLinkedFarmerId() {
        return linkedFarmerId;
    }

    public void setLinkedFarmerId(String linkedFarmerId) {
        this.linkedFarmerId = linkedFarmerId;
    }
}
