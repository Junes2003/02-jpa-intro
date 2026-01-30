package org.example.jpa02jpaintro.repository;

import org.example.jpa02jpaintro.model.Customer;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CustomerRepository extends JpaRepository<Customer, Long> {
    // JpaRepository provides CRUD methods out of the box:
    // - save()
    // - findById()
    // - findAll()
    // - deleteById()
    // - count()
    // and many more!
}