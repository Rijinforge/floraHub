package com.luminar.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.luminar.entity.Payment;

public interface PaymentRepository extends JpaRepository<Payment,Integer> {
 
	Optional<Payment> findBySaleId(Integer saleId);
	
}
