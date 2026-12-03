package com.luminar.service;

import java.util.List;

import com.luminar.entity.Customer;

public interface CustomerService {
	public void storeCustomer(Customer customer);
	
	public Customer getCustomerById(Integer id);
	
	public List<Customer> getAllCustomer();
	
	public void removeCustomer(Integer id);
	
	public Integer getTotalCustomers();
}
