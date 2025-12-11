package com.example.securecustomerapi.repository;

import com.example.securecustomerapi.entity.Customer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CustomerRepository extends JpaRepository<Customer, Long> {
    
    boolean existsByEmail(String email);

    @Query("SELECT c FROM Customer c WHERE c.fullName LIKE %?1% OR c.email LIKE %?1%")
    List<Customer> search(String keyword);
}