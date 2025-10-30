package com.consdata.recruitment;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class OrderController {
    private final OrderService orderService;
    /*
     * 1. Napisz usługę zwracającą listę klientów
     * 2. Napisz usługę zmieniającą adres email danego klienta
     * 3. Napisz usługę, która zwraca listę zamówień dla danego klienta
     * 4. Napisz usługę, która zwraca całkowitą wartość sprzedanych produktów,
     * pogrupowanych na kategorie
     * 5. Napisz test jednostkowy, weryfikujący logikę z pkt. 3
     */

    @GetMapping("/customers")
    public ResponseEntity<List<Customer>> getCustomers() {
        return ResponseEntity.ok(orderService.getCustomers());
    }

    @DeleteMapping("/customers/{customerId}")
    public ResponseEntity<Void> deleteCustomer(@PathVariable("customerId") Long customerId) {
        orderService.deleteCustomer(customerId);
        return ResponseEntity.noContent().build();
    }

}
