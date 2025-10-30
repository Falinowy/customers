package com.consdata.recruitment;

import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;

@Service
@RequiredArgsConstructor
public class InitService {

        private final InMemoryDatabase database;

        @PostConstruct
        public void init() {
                Customer customer1 = database.addCustomer(Customer.builder()
                                .firstName("John")
                                .lastName("Kowalski")
                                .email("john.kowalski@gmail.com")
                                .build());
                Customer customer2 = database.addCustomer(Customer.builder()
                                .firstName("Ana")
                                .lastName("Nowak")
                                .email("ana.nowak@gmail.com")
                                .build());

                Product product1 = database.addProduct(Product.builder()
                                .name("Laptop")
                                .price(new BigDecimal("3000.00"))
                                .category("Electronics")
                                .build());
                Product product2 = database.addProduct(Product.builder()
                                .name("Smartphone")
                                .price(new BigDecimal("2000.00"))
                                .category("Electronics")
                                .build());
                Product product3 = database.addProduct(Product.builder()
                                .name("Desk")
                                .price(new BigDecimal("500.00"))
                                .category("Furniture")
                                .build());

                database.addOrder(Order.builder()
                                .customerId(customer1.getId())
                                .productIds(List.of(product1.getId(), product2.getId()))
                                .status(OrderStatus.NEW)
                                .build());
                database.addOrder(Order.builder()
                                .customerId(customer2.getId())
                                .productIds(List.of(product3.getId()))
                                .status(OrderStatus.PROCESSING)
                                .build());
        }
}
