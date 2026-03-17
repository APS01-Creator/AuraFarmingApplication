package com.aurafarming.dao;

import com.aurafarming.model.nouns.CropPlan;
import com.aurafarming.util.AppPaths;
import com.aurafarming.util.FileStoreUtil;

import java.util.List;
import java.util.Optional;

public class CropPlanDao implements BaseDao<CropPlan, String> {
    @Override
    public List<CropPlan> findAll() {
        return FileStoreUtil.readList(AppPaths.CROP_PLANS_FILE);
    }

    @Override
    public Optional<CropPlan> findById(String id) {
        return findAll().stream().filter(x -> x.getPlanId().equalsIgnoreCase(id)).findFirst();
    }

    @Override
    public void save(CropPlan data) {
        List<CropPlan> all = findAll();
        all.add(data);
        FileStoreUtil.writeList(AppPaths.CROP_PLANS_FILE, all);
    }

    @Override
    public void update(CropPlan data) {
        List<CropPlan> all = findAll();
        for (int i = 0; i < all.size(); i++) {
            if (all.get(i).getPlanId().equalsIgnoreCase(data.getPlanId())) {
                all.set(i, data);
                FileStoreUtil.writeList(AppPaths.CROP_PLANS_FILE, all);
                return;
            }
        }
    }
}
