package com.luminar.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.luminar.entity.Customer;

public interface CustomerRepository extends JpaRepository<Customer,Integer> {
	@Query(value = "SELECT COUNT(customer_id) FROM customers", nativeQuery = true)
	Integer totalCustomersCount();
}
