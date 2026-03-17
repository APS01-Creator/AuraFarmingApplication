package com.aurafarming.dao;

import com.aurafarming.model.nouns.YieldLog;
import com.aurafarming.util.AppPaths;
import com.aurafarming.util.FileStoreUtil;

import java.util.List;
import java.util.Optional;

public class YieldLogDao implements BaseDao<YieldLog, String> {
    @Override
    public List<YieldLog> findAll() {
        return FileStoreUtil.readList(AppPaths.YIELD_LOGS_FILE);
    }

    @Override
    public Optional<YieldLog> findById(String id) {
        return findAll().stream().filter(x -> x.getLogId().equalsIgnoreCase(id)).findFirst();
    }

    @Override
    public void save(YieldLog data) {
        List<YieldLog> all = findAll();
        all.add(data);
        FileStoreUtil.writeList(AppPaths.YIELD_LOGS_FILE, all);
    }

    @Override
    public void update(YieldLog data) {
        List<YieldLog> all = findAll();
        for (int i = 0; i < all.size(); i++) {
            if (all.get(i).getLogId().equalsIgnoreCase(data.getLogId())) {
                all.set(i, data);
                FileStoreUtil.writeList(AppPaths.YIELD_LOGS_FILE, all);
                return;
            }
        }
    }
}
