package com.example.ecommerce.repository;

import com.example.ecommerce.model.Product;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.stereotype.Repository;

@Repository
public class ProductMongoRepository {

    private final MongoTemplate mongoTemplate;


    public ProductMongoRepository(MongoTemplate mongoTemplate) {
        this.mongoTemplate = mongoTemplate;
    }

    public Product findById(Long id) {
        return mongoTemplate.findById(id, Product.class, "products");
    }
}
