package ru.laker.entity.dto;

import lombok.Data;

import java.math.BigDecimal;

@Data
public class OrderItemDto {

    private Long productId;

    private BigDecimal quantity;
}
