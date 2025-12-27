package com.example.ecommerce.service;

import com.example.ecommerce.cache.ProductCache;
import com.example.ecommerce.model.Product;

public class ProductService {

    private final ProductCache cache = new ProductCache();

    public Product getProduct(Long id) {
        Product cached = cache.get(id);
        if (cached != null) {
            System.out.println("Cache HIT");
            return cached;
        }

        System.out.println("Cache MISS - fetching from DB");
        Product product = fetchFromDatabase(id);
        cache.put(product);
        return product;
    }

    private Product fetchFromDatabase(Long id) {
        return new Product(id, "Laptop", 50000);
    }
}
