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
import ru.laker.entity.Customer;
import ru.laker.service.CustomerService;
import tools.jackson.databind.ObjectMapper;

import java.util.UUID;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/users")
public class CustomerRestController {

    private final CustomerService customerService;
    private final ObjectMapper objectMapper;

    @GetMapping(produces = "application/json")
    public ResponseEntity<String> getAllCustomers(@PageableDefault(page = 0, size = 10) Pageable pageable) {
        Page<Customer> pageDto = customerService.getAllCustomers(pageable);

        String json = objectMapper.writeValueAsString(pageDto);

        return new ResponseEntity<>(json, HttpStatus.OK);
    }

    @GetMapping(value = "/{id}", produces = "application/json")
    public ResponseEntity<String> getCustomerById(@PathVariable UUID id) {
        Customer customer = customerService.getCustomerById(id);

        String json = objectMapper.writeValueAsString(customer);

        return new ResponseEntity<>(json, HttpStatus.OK);
    }

    @PostMapping(value = "/create", produces = "application/json")
    public ResponseEntity<String> createCustomer(@RequestBody String request) {
        Customer customer = objectMapper.readValue(request, Customer.class);

        Customer savedCustomer = customerService.saveCustomer(customer);

        String json = objectMapper.writeValueAsString(savedCustomer);

        return new ResponseEntity<>(json, HttpStatus.CREATED);
    }

    @PutMapping(value = "/{id}", produces = "application/json")
    public ResponseEntity<String> updateCustomer(@PathVariable UUID id, @RequestBody String request) {
        Customer customer = objectMapper.readValue(request, Customer.class);

        Customer updatedCustomer = customerService.updateCustomerById(id, customer);

        String json = objectMapper.writeValueAsString(updatedCustomer);

        return new ResponseEntity<>(json, HttpStatus.OK);
    }

    @DeleteMapping(value = "/{id}", produces = "application/json")
    public ResponseEntity<HttpStatus> deleteCustomer(@PathVariable UUID id) {
        customerService.deleteCustomerById(id);

        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
}
