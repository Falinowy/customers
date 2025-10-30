package com.consdata.recruitment;

import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Order {
    private Long id;
    @NotNull
    private Long customerId;
    @NotNull
    private List<Long> productIds;
    @NotNull
    private OrderStatus status;
}

enum OrderStatus {NEW, PROCESSING, COMPLETED}