package ru.laker.service;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import ru.laker.entity.Product;

public interface ProductService {

    Page<Product> getAllProducts(Pageable pageable);

    Product getProductById(Long id);

    Product createProduct(Product product);

    Product updateProduct(Long id, Product productDetails);

    void deleteProduct(Long id);
}
