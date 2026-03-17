package com.aurafarming.dao;

import com.aurafarming.model.nouns.FarmerProfile;
import com.aurafarming.util.AppPaths;
import com.aurafarming.util.FileStoreUtil;

import java.util.List;
import java.util.Optional;

public class FarmerDao implements BaseDao<FarmerProfile, String> {
    @Override
    public List<FarmerProfile> findAll() {
        return FileStoreUtil.readList(AppPaths.FARMERS_FILE);
    }

    @Override
    public Optional<FarmerProfile> findById(String farmerId) {
        return findAll().stream().filter(x -> x.getFarmerId().equalsIgnoreCase(farmerId)).findFirst();
    }

    @Override
    public void save(FarmerProfile data) {
        List<FarmerProfile> all = findAll();
        all.add(data);
        FileStoreUtil.writeList(AppPaths.FARMERS_FILE, all);
    }

    @Override
    public void update(FarmerProfile data) {
        List<FarmerProfile> all = findAll();
        for (int i = 0; i < all.size(); i++) {
            if (all.get(i).getFarmerId().equalsIgnoreCase(data.getFarmerId())) {
                all.set(i, data);
                FileStoreUtil.writeList(AppPaths.FARMERS_FILE, all);
                return;
            }
        }
    }
}
