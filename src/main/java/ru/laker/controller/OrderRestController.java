package ru.laker.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import ru.laker.entity.Order;
import ru.laker.entity.dto.OrderRequestDto;
import ru.laker.service.OrderService;
import tools.jackson.databind.ObjectMapper;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/orders")
public class OrderRestController {

    private final OrderService orderService;
    private final ObjectMapper objectMapper;

     @PostMapping("/create")
     public ResponseEntity<String> createOrder(@RequestBody String request) {
         OrderRequestDto requestDto = objectMapper.readValue(request, OrderRequestDto.class);

         Order createdOrder = orderService.createOrder(requestDto);

         String json = objectMapper.writeValueAsString(createdOrder);

         return new ResponseEntity<>(json, HttpStatus.CREATED);
     }

     @GetMapping("/{id}")
     public ResponseEntity<String> getOrderById(@PathVariable Long id) {
         Order order = orderService.getOrderById(id);

         String json = objectMapper.writeValueAsString(order);
         return new ResponseEntity<>(json, HttpStatus.OK);
     }
}
