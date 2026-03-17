package com.aurafarming.dao;

import com.aurafarming.model.nouns.UserAccount;
import com.aurafarming.util.AppPaths;
import com.aurafarming.util.FileStoreUtil;

import java.util.List;
import java.util.Optional;

public class UserDao implements BaseDao<UserAccount, String> {
    @Override
    public List<UserAccount> findAll() {
        return FileStoreUtil.readList(AppPaths.USERS_FILE);
    }

    @Override
    public Optional<UserAccount> findById(String username) {
        return findAll().stream().filter(x -> x.getUsername().equalsIgnoreCase(username)).findFirst();
    }

    @Override
    public void save(UserAccount data) {
        List<UserAccount> all = findAll();
        all.add(data);
        FileStoreUtil.writeList(AppPaths.USERS_FILE, all);
    }

    @Override
    public void update(UserAccount data) {
        List<UserAccount> all = findAll();
        for (int i = 0; i < all.size(); i++) {
            if (all.get(i).getUsername().equalsIgnoreCase(data.getUsername())) {
                all.set(i, data);
                FileStoreUtil.writeList(AppPaths.USERS_FILE, all);
                return;
            }
        }
    }
}
