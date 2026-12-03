package com.luminar.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.luminar.entity.Customer;
import com.luminar.service.CustomerService;

import jakarta.servlet.http.HttpSession;

@Controller
@RequestMapping("/customers")
public class CustomerController {
	@Autowired
	private CustomerService customerService;

	
	@GetMapping
	public String customer(Model model,HttpSession session) {
		Boolean isLogged = (Boolean) session.getAttribute("isLogged");
		if (isLogged != null && isLogged) {
			model.addAttribute("customers", customerService.getAllCustomer());
			model.addAttribute("customer", new Customer());
			return "customer";
		} else {
			return "redirect:/";
		}
		
		
	}

	@PostMapping("/save")
	public String saveCustomer(@ModelAttribute("customer") Customer customer) {
		customerService.storeCustomer(customer);
		return "redirect:/customers";
	}

	@GetMapping("/edit/{id}")
	public String editCustomer(@PathVariable Integer id, Model model) {
		Customer customer = customerService.getCustomerById(id);
		if (customer != null) {
			model.addAttribute("customers", customerService.getAllCustomer());
			model.addAttribute("customer", customer);
			return "customer";
		} else {
			return "redirect:/customers";
		}
	}

	@GetMapping("/delete/{id}")
	public String deleteCustomer(@PathVariable Integer id) {
		customerService.removeCustomer(id);
		return "redirect:/customers";

	}

}