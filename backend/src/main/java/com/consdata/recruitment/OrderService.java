package com.consdata.recruitment;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class OrderService {
    private final InMemoryDatabase db;

    public List<Customer> getCustomers() {
        return db.getCustomers();
    }

    public void deleteCustomer(Long customerId) {
        db.deleteCustomer(customerId);
    }

    // TODO

}
