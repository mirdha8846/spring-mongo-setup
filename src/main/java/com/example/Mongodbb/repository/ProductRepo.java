package com.example.Mongodbb.repository;

import com.example.Mongodbb.entity.Product;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface ProductRepo extends MongoRepository<Product,String> {


}
