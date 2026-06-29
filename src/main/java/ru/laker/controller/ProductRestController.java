package ru.laker.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import ru.laker.entity.Product;
import ru.laker.service.ProductService;
import tools.jackson.databind.ObjectMapper;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/products")
public class ProductRestController {

    private final ProductService productService;
    private final ObjectMapper objectMapper;

    @GetMapping
    public ResponseEntity<String> getAllProducts(@PageableDefault(page = 0, size = 10) Pageable pageable) {
        Page<Product> productsPage = productService.getAllProducts(pageable);

        String json = objectMapper.writeValueAsString(productsPage);

        return new ResponseEntity<>(json, HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<String> getProductById(@PathVariable Long id) {
        Product product = productService.getProductById(id);

        String json = objectMapper.writeValueAsString(product);

        return new ResponseEntity<>(json, HttpStatus.OK);
    }

    @PostMapping("/create")
    public ResponseEntity<String> createProduct(@RequestBody String request) {
        Product product = objectMapper.readValue(request, Product.class);

        Product savedProduct = productService.createProduct(product);

        String json = objectMapper.writeValueAsString(savedProduct);

        return new ResponseEntity<>(json, HttpStatus.CREATED);
    }

    @PutMapping
    public ResponseEntity<String> updateProduct(@RequestBody String request, Long id) {
        Product product = objectMapper.readValue(request, Product.class);

        Product updatedProduct = productService.updateProduct(id, product);

        String json = objectMapper.writeValueAsString(updatedProduct);

        return new ResponseEntity<>(json, HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<HttpStatus> deleteProduct(@PathVariable Long id) {
        productService.deleteProduct(id);

        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
}