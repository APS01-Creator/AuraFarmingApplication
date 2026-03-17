package com.aurafarming.dao;

import com.aurafarming.model.enums.CropType;
import com.aurafarming.model.enums.District;
import com.aurafarming.model.nouns.MarketPrice;
import com.aurafarming.util.AppPaths;
import com.aurafarming.util.FileStoreUtil;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class MarketPriceDao implements BaseDao<MarketPrice, String> {
    @Override
    public List<MarketPrice> findAll() {
        List<String> lines = FileStoreUtil.readTextLines(AppPaths.PRICES_FILE);
        List<MarketPrice> prices = new ArrayList<>();
        for (String line : lines) {
            if (line.isBlank() || line.startsWith("district,")) {
                continue;
            }
            String[] p = line.split(",");
            if (p.length != 4) {
                continue;
            }
            prices.add(new MarketPrice(District.valueOf(p[0]), CropType.valueOf(p[1]), LocalDate.parse(p[2]),
                    Double.parseDouble(p[3])));
        }
        return prices;
    }

    @Override
    public Optional<MarketPrice> findById(String id) {
        return Optional.empty();
    }

    @Override
    public void save(MarketPrice data) {
        List<MarketPrice> all = findAll();
        all.add(data);
        writeAll(all);
    }

    @Override
    public void update(MarketPrice data) {
        List<MarketPrice> all = findAll();
        for (int i = 0; i < all.size(); i++) {
            MarketPrice item = all.get(i);
            if (item.getDistrict() == data.getDistrict() && item.getCropType() == data.getCropType()
                    && item.getDate().equals(data.getDate())) {
                all.set(i, data);
                writeAll(all);
                return;
            }
        }
        all.add(data);
        writeAll(all);
    }

    private void writeAll(List<MarketPrice> all) {
        StringBuilder csv = new StringBuilder("district,crop,date,price\n");
        for (MarketPrice item : all) {
            csv.append(item.getDistrict()).append(",")
                    .append(item.getCropType()).append(",")
                    .append(item.getDate()).append(",")
                    .append(item.getPricePerQuintal()).append("\n");
        }
        FileStoreUtil.writeText(AppPaths.PRICES_FILE, csv.toString());
    }
}
