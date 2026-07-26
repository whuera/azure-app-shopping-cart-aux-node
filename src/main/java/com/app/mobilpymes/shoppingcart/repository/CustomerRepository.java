package com.app.mobilpymes.shoppingcart.repository;

import com.app.mobilpymes.shoppingcart.entity.Customer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public
interface CustomerRepository extends JpaRepository<Customer, Long> {

    Customer findTopByOrderByIdDesc();

    Optional<Customer> findByEmail(String email);

    Optional<Customer> findByEmailAndDocumentId(String email, String documentId);

    List<Customer> findByPasswordIsNotNullAndLastLoginAtIsNotNull();
}
