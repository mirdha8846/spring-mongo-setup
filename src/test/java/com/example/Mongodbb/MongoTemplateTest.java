package com.example.Mongodbb;

import com.example.Mongodbb.entity.Order;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.data.mongodb.core.query.Query;
import org.springframework.data.mongodb.core.query.Update;

import java.util.Date;
import java.util.List;

@SpringBootTest
public class MongoTemplateTest {

    @Autowired
    private MongoTemplate mongoTemplate;

    @Test
    public void templateTest(){
        //this shows that we can direct use this mongotemplate no need to mongoRepository
        List<Order> orderList1=mongoTemplate.findAll(Order.class);

        Query query1= new Query(
                Criteria.where("status").in("READY","pending").and("totalPrice").gt(120));

    Query query2=new Query(
            new Criteria().orOperator(
                    Criteria.where("totalPrice").lte(120),
                    Criteria.where("status").is("pending")
            )
    );
     query2.fields().include("status", "id");

     query2.limit(2);
     List<Order> orderList2=mongoTemplate.find(query2, Order.class);
        List<Order> orderList3=mongoTemplate.find(query1, Order.class);
    }
   @Test
    public void UpdateTest(){
       Query query = new Query(
               Criteria.where("status").is("READY")
       );
       Update update=new Update().set("status","shipped").set("updatedAt", new Date());
       mongoTemplate.updateMulti(query,update, Order.class);
   }
}
