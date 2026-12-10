package net.hamza.orderservice;

import net.hamza.orderservice.entities.Order;
import net.hamza.orderservice.entities.ProductItem;
import net.hamza.orderservice.enums.OrderState;
import net.hamza.orderservice.repositories.OrderRepository;
import net.hamza.orderservice.repositories.ProductItemRepository;
import net.hamza.orderservice.restclients.InventoryRestClient;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.context.annotation.Bean;

import java.time.LocalDate;
import java.util.List;
import java.util.Random;
import java.util.UUID;

@SpringBootApplication
@EnableFeignClients
public class OrderServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(OrderServiceApplication.class, args);
    }
    @Bean
    CommandLineRunner commandLineRunner(OrderRepository orderRepository, ProductItemRepository productItemRepository, InventoryRestClient inventoryRestClient){
        return args -> {
            //List<Product> allproducts = inventoryRestClient.getAllProducts();
            List<String> productIds = List.of("P01","P02","P03");
            for (int i=0; i<4; i++){
                Order order = Order.builder()
                        .id(UUID.randomUUID().toString())
                        .date(LocalDate.now())
                        .state(OrderState.PENDING)
                        .build();
                Order savedOrder = orderRepository.save(order);

                productIds.forEach(pId->{
                    ProductItem productItem = ProductItem.builder()
                            .productId(pId)
                            .quantity(new Random().nextInt(20))
                            .price(Math.random()*7000 + 3000)
                            .order(savedOrder)
                            .build();
                    productItemRepository.save(productItem);
                });

            }

        };
    }
}