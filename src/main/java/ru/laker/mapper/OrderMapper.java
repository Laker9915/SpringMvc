package ru.laker.mapper;

import org.springframework.stereotype.Component;
import ru.laker.entity.Order;
import ru.laker.entity.dto.OrderDto;

@Component
public class OrderMapper {

    public OrderDto toDto(Order entity) {
        if (entity == null) {
            return null;
        }
        return new OrderDto(
                entity.getOrderId(),
                entity.getProduct(),
                entity.getAmount(),
                entity.getStatus()
        );
    }

    public Order toEntity(OrderDto dto) {
        if (dto == null) {
            return null;
        }
        Order order = new Order();
        order.setOrderId(dto.getOrderId());
        order.setProduct(dto.getProduct());
        order.setAmount(dto.getAmount());
        order.setStatus(dto.getStatus());

        return order;
    }
}