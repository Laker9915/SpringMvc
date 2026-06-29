package ru.laker.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ru.laker.entity.Order;

import java.util.UUID;

public interface OrderRepository extends JpaRepository<Order, UUID> {
}
