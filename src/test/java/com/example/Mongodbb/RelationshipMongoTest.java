package com.example.Mongodbb;

import com.example.Mongodbb.entity.Address;
import com.example.Mongodbb.entity.Order;
import com.example.Mongodbb.entity.Product;
import com.example.Mongodbb.repository.OrderRepo;
import com.example.Mongodbb.repository.ProductRepo;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

@SpringBootTest
public class RelationshipMongoTest {
    @Autowired
    private OrderRepo orderRepo;
    @Autowired
    private ProductRepo productRepo;

    @Test
    public void testOrderCreation() {

        //to create order first we have to create products and have to save manually
        //becasue here there is no cascading so we have to save manually

        Product laptop = Product.builder()
                .name("Gaming Laptop")
                .category("Electronics")
                .price(1299.99)
                .build();
        //saved to db
        laptop = productRepo.save(laptop);

        Product phone = Product.builder()
                .name("IPhon 22")
                .category("Electronics")
                .price(1699.99)
                .build();
       //saved to db
        phone = productRepo.save(phone);

//creating order
        Order order = Order.builder()
                .status("READY")
                .quantity(2)
                .totalPrice(100.0)
                .products(List.of(laptop, phone))
                .address(Address.builder()
                        .line1("LIne 1 Address")
                        .city("Delhi")
                        .state("Delhi")
                        .build())
                .build();
//saved to db
        order = orderRepo.insert(order);

        System.out.println(order.getStatus());
    }

    @Test
    public void testOrderFetch() {
//        var orders = orderRepository.findByAddressCity("Delhi");
        var orders = orderRepo.findByCity("Delhi");

        orders.forEach(System.out::println);
    }

}
