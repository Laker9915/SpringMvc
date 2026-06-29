package ru.laker.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import ru.laker.entity.Customer;
import ru.laker.entity.Order;
import ru.laker.entity.OrderItem;
import ru.laker.entity.Product;
import ru.laker.entity.dto.OrderItemDto;
import ru.laker.entity.dto.OrderRequestDto;
import ru.laker.entity.enums.OrderStatus;
import ru.laker.repository.CustomerRepository;
import ru.laker.repository.OrderRepository;
import ru.laker.repository.ProductRepository;
import ru.laker.service.OrderService;
import ru.laker.util.exception.CustomerNotFoundException;
import ru.laker.util.exception.OrderNotFoundException;
import ru.laker.util.exception.ProductNotFoundException;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class OrderServiceImpl implements OrderService {

    private final OrderRepository orderRepository;
    private final CustomerRepository customerRepository;
    private final ProductRepository productRepository;

    @Override
    public Order createOrder(OrderRequestDto orderRequest) {
        Customer customer = customerRepository.findById(orderRequest.getCustomerId())
                .orElseThrow(() -> new CustomerNotFoundException("Customer not found for uuid: " + orderRequest.getCustomerId()));

        BigDecimal totalPrice = BigDecimal.ZERO;
        List<OrderItem> orderItems = new ArrayList<>();

        for (OrderItemDto itemDto : orderRequest.getOrderItems()) {
            Product product = productRepository.findById(itemDto.getProductId())
                    .orElseThrow(() -> new ProductNotFoundException("Product not found for id: " + itemDto.getProductId()));

            BigDecimal itemTotal = product.getPrice().multiply(itemDto.getQuantity());
            totalPrice = totalPrice.add(itemTotal);

            OrderItem orderItem = new OrderItem();
            orderItem.setProduct(product);
            orderItem.setQuantity(itemDto.getQuantity());
            orderItem.setPriceAtPurchase(product.getPrice());

            product.setQuantityInStock(product.getQuantityInStock().subtract(itemDto.getQuantity()));
            productRepository.save(product);

            orderItems.add(orderItem);
        }

        Order order = new Order();
        order.setCustomer(customer);
        order.setShippingAddress(orderRequest.getShippingAddress());
        order.setTotalPrice(totalPrice);
        order.setStatus(OrderStatus.NEW);
        order.setOrderDate(LocalDate.now());

        orderItems.forEach(item -> item.setOrder(order));
        order.setOrderItems(orderItems);

        return orderRepository.save(order);
    }

    @Override
    public Order getOrderById(Long orderId) {
        return orderRepository.findById(orderId)
                .orElseThrow(() -> new OrderNotFoundException("Order not found for id: " + orderId));
    }
}
