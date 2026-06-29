package ru.laker.service;

import ru.laker.entity.Order;
import ru.laker.entity.dto.OrderRequestDto;

public interface OrderService {

    Order createOrder(OrderRequestDto order);

    Order getOrderById(Long orderId);
}
