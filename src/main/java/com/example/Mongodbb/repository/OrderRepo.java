package com.example.Mongodbb.repository;

import com.example.Mongodbb.entity.Order;
import org.springframework.data.mongodb.core.aggregation.BooleanOperators;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.mongodb.repository.Query;

import java.util.List;

public interface OrderRepo extends MongoRepository<Order,String> {
//these both shows that we can write more queries like we do in jpa which is automatically handle our mongodbtempalte
List<Order> findByStatusAndQuantityGreaterThan(String status,Integer quantity);
List<Order> findByStatusAndQunatityGreaterThanOrderByCreatedAtDesc(String status,Integer quantity);

//this shows that we can use our custom queries
@Query("{'status':?0,'totalprice:?1'}")
    List<Order>findOrderByStatusAndPrice(String status,Double price);

//this shows that we can query on embeded table also
List<Order>findByAddressCity(String city);


//this shows that we can ignore unimportant fields by giving our needed fields in fields variable
 @Query(value = "{'address.city':?0}",fields = "{'_id':1,'quantity':1}")
 List<Order> findByCity(String city);
}
