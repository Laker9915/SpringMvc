package ru.laker.entity.dto;

import lombok.Data;

import java.util.List;
import java.util.UUID;

@Data
public class OrderRequestDto {

    private UUID customerId;

    private String shippingAddress;

    private List<OrderItemDto> orderItems;
}
