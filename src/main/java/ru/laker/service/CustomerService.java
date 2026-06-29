package ru.laker.service;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import ru.laker.entity.Customer;

import java.util.UUID;

public interface CustomerService {


    Page<Customer> getAllCustomers(Pageable pageable);

    Customer getCustomerById(UUID id);

    Customer saveCustomer(Customer user);

    Customer updateCustomerById(UUID id, Customer user);

    void deleteCustomerById(UUID id);
}
