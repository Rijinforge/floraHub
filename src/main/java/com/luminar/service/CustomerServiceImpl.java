package com.luminar.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.luminar.entity.Customer;
import com.luminar.repository.CustomerRepository;

@Service
public class CustomerServiceImpl implements CustomerService{
	@Autowired
	private CustomerRepository customerRepository;

	@Override
	public void storeCustomer(Customer customer) {
		if(customer.getCustomerId() == null) {
			customerRepository.save(customer);
		}else {
			Customer updateCustomer = customerRepository.findById(customer.getCustomerId()).get();
			updateCustomer.setCustomerName(customer.getCustomerName());
			updateCustomer.setCustomerAddress(customer.getCustomerAddress());
			updateCustomer.setCustomerPhone(customer.getCustomerPhone());
			customerRepository.save(updateCustomer);
		}
		
	}

	@Override
	public Customer getCustomerById(Integer id) {
		return customerRepository.findById(id).orElse(null);
	}

	@Override
	public List<Customer> getAllCustomer() {
		
		return customerRepository.findAll();
	}

	@Override
	public void removeCustomer(Integer id) {
		customerRepository.deleteById(id);
		
	}

	@Override
	public Integer getTotalCustomers() {
		
		return customerRepository.totalCustomersCount();
	}
	
	
}
