package ru.laker.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ru.laker.entity.Product;

public interface ProductRepository extends JpaRepository<Product, Long> {
}
