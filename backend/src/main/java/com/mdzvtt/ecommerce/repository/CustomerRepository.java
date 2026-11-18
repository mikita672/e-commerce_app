package com.mdzvtt.ecommerce.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.mdzvtt.ecommerce.entity.Customer;

public interface CustomerRepository extends JpaRepository<Customer, Long> {

}
