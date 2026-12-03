package com.luminar.service;

import java.util.List;

import com.luminar.entity.Payment;

public interface PaymentService {
	public void storePayment(Payment payment);
	
	public List<Payment> getAllPayments();
	
	public Payment getPaymentById(Integer id);
	
	public void removePaymentById(Integer id);
}
