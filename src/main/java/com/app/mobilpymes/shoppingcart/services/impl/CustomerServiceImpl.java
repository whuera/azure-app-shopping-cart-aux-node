package com.app.mobilpymes.shoppingcart.services.impl;

import com.app.mobilpymes.shoppingcart.entity.Customer;
import com.app.mobilpymes.shoppingcart.repository.CustomerRepository;
import com.app.mobilpymes.shoppingcart.services.CustomerService;
import com.app.mobilpymes.shoppingcart.utils.ShoppingCartEnum;
import lombok.AllArgsConstructor;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Objects;

@Service
@AllArgsConstructor
public class CustomerServiceImpl implements CustomerService {

    private final CustomerRepository customerRepository;
    private final BCryptPasswordEncoder passwordEncoder;

    @Override
    public Customer createCustomer(Customer customer) {
        if (Objects.isNull(customer)) {
            return null;
        }
        customer.setStatus(ShoppingCartEnum.CUSTOMER_CREATE.type);
        return customerRepository.save(customer);
    }

    @Override
    public Customer updateCustomer(Customer customer) {
        if (Objects.isNull(customer) || Objects.isNull(customer.getId())) {
            return null;
        }
        Customer customerDB = getCustomer(customer.getId());
        if (Objects.isNull(customerDB)) {
            return null;
        }
        customer.setStatus(ShoppingCartEnum.CUSTOMER_UPDATE.type);
        return customerRepository.save(customer);
    }

    @Override
    public Customer deleteCustomer(long id) {
        Customer customerDB = getCustomer(id);
        if (Objects.isNull(customerDB)) {
            return null;
        }
        customerDB.setStatus(ShoppingCartEnum.CUSTOMER_DELETE.type);
        return customerRepository.save(customerDB);
    }

    @Override
    public Customer getCustomer(Long id) {
        if (Objects.isNull(id)) {
            return null;
        }
        return customerRepository.findById(id).orElse(null);
    }

    @Override
    public List<Customer> listAllCustomer() {
        return customerRepository.findAll();
    }

    @Override
    public Customer getLatestCustomer() {
        return customerRepository.findTopByOrderByIdDesc();
    }

    @Override
    public Customer findByEmail(String email) {
        if (Objects.isNull(email) || email.isBlank()) {
            return null;
        }
        return customerRepository.findByEmail(email).orElse(null);
    }

    @Override
    public Customer setupCredentials(String email, String documentId, String rawPassword) {
        if (Objects.isNull(email) || Objects.isNull(documentId) || Objects.isNull(rawPassword)) {
            return null;
        }
        Customer customer = customerRepository
                .findByEmailAndDocumentId(email, documentId)
                .orElse(null);
        if (Objects.isNull(customer)) {
            return null;
        }
        customer.setPassword(passwordEncoder.encode(rawPassword));
        return customerRepository.save(customer);
    }

    @Override
    public Customer login(String email, String rawPassword) {
        if (Objects.isNull(email) || Objects.isNull(rawPassword)) {
            return null;
        }
        Customer customer = customerRepository.findByEmail(email).orElse(null);
        if (Objects.isNull(customer) || Objects.isNull(customer.getPassword())) {
            return null;
        }
        if (!passwordEncoder.matches(rawPassword, customer.getPassword())) {
            return null;
        }
        customer.setLastLoginAt(LocalDateTime.now());
        return customerRepository.save(customer);
    }

    @Override
    public List<Customer> listLoggedInCustomers() {
        return customerRepository.findByPasswordIsNotNullAndLastLoginAtIsNotNull();
    }

    @Override
    public Customer verifyIdentity(String email, String documentId) {
        if (Objects.isNull(email) || Objects.isNull(documentId)) {
            return null;
        }
        return customerRepository.findByEmailAndDocumentId(email, documentId).orElse(null);
    }
}
