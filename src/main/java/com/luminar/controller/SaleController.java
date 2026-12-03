package com.luminar.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.luminar.entity.Sale;
import com.luminar.service.CustomerService;
import com.luminar.service.SaleService;

import jakarta.servlet.http.HttpSession;

@Controller
@RequestMapping("/sales")
public class SaleController {
	@Autowired
	private SaleService saleService;

	@Autowired
	private CustomerService customerService;

	@GetMapping
	public String sales(Model model,HttpSession session) {
		
		Boolean isLogged = (Boolean) session.getAttribute("isLogged");
		if (isLogged != null && isLogged) {
			model.addAttribute("sales", saleService.getSales());
			model.addAttribute("sale", new Sale());
			model.addAttribute("customers", customerService.getAllCustomer());
			return "sales";
		} else {
			return "redirect:/";
		}
	}

	@PostMapping("/save")
	public String saveSale(@ModelAttribute("sale") Sale sale) {
		saleService.storeSale(sale);
		return "redirect:/sales";
	}

	@GetMapping("/edit/{id}")
	public String editSale(@PathVariable Integer id, Model model) {
		Sale sale = saleService.getSaleById(id);
		if (sale != null) {
			model.addAttribute("sales", saleService.getSales());
			model.addAttribute("sale", sale);
			model.addAttribute("customers", customerService.getAllCustomer());
			return "sales";
		} else {
			return "redirect:/sales";
		}
	}
	
	@GetMapping("/delete/{id}")
	public String deleteSale(@PathVariable Integer id) {
		saleService.removeSaleById(id);
		return "redirect:/sales";
		
	}
}
