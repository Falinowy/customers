package com.consdata.recruitment;

import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicLong;

@Repository
public class InMemoryDatabase {
    private final Map<Long, Customer> customers = new HashMap<>();
    private final Map<Long, Product> products = new HashMap<>();
    private final Map<Long, Order> orders = new HashMap<>();
    private final AtomicLong idGenerator = new AtomicLong(1);

    public Customer addCustomer(Customer c) {
        c.setId(idGenerator.getAndIncrement());
        customers.put(c.getId(), c);
        return c;
    }

    public Product addProduct(Product p) {
        p.setId(idGenerator.getAndIncrement());
        products.put(p.getId(), p);
        return p;
    }

    public Order addOrder(Order o) {
        o.setId(idGenerator.getAndIncrement());
        orders.put(o.getId(), o);
        return o;
    }

    public List<Customer> getCustomers() {
        return new ArrayList<>(customers.values());
    }

    public void deleteCustomer(Long customerId) {
        customers.remove(customerId);
    }
}
