package com.luminar.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.luminar.entity.Payment;
import com.luminar.repository.PaymentRepository;

@Service
public class PaymentServiceImpl implements PaymentService {
	@Autowired
	private PaymentRepository paymentRepository;

	@Override
	public void storePayment(Payment payment) {
		System.out.println(payment.getSaleId());
		boolean isExisting = paymentRepository.findBySaleId(payment.getSaleId()).isPresent();
		if(payment.getPaymentId() == null && !isExisting) {
			paymentRepository.save(payment);
		} else if(payment.getPaymentId() != null) {
			Payment updatePayment = paymentRepository.findById(payment.getPaymentId()).get();
			updatePayment.setPaymentDate(payment.getPaymentDate());
			updatePayment.setPaymentMode(payment.getPaymentMode());
			updatePayment.setPaymentStatus(payment.getPaymentStatus());
			updatePayment.setSaleId(payment.getSaleId());
			paymentRepository.save(updatePayment);

			
		}
		
	}

	@Override
	public List<Payment> getAllPayments() {
		
		return paymentRepository.findAll();
	}

	@Override
	public Payment getPaymentById(Integer id) {
		
		return paymentRepository.findById(id).orElse(null);
	}

	@Override
	public void removePaymentById(Integer id) {
		paymentRepository.deleteById(id);
	}

}
