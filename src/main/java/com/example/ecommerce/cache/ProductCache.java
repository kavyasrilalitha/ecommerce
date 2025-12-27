package com.example.ecommerce.cache;

import com.example.ecommerce.model.Product;
import java.util.HashMap;
import java.util.Map;

public class ProductCache {

    private final Map<Long, Product> cache = new HashMap<>();
    private final Map<Long, Long> timestamps = new HashMap<>();
    private final long TTL = 10_000; // 10 seconds

    public Product get(Long id) {
        if (!cache.containsKey(id)) return null;

        long now = System.currentTimeMillis();
        if (now - timestamps.get(id) > TTL) {
            cache.remove(id);
            timestamps.remove(id);
            return null;
        }
        return cache.get(id);
    }

    public void put(Product product) {
        cache.put(product.getId(), product);
        timestamps.put(product.getId(), System.currentTimeMillis());
    }
}
