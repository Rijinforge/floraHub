package com.luminar.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.luminar.entity.Payment;
import com.luminar.service.PaymentService;
import com.luminar.service.SaleService;

import jakarta.servlet.http.HttpSession;

@Controller
@RequestMapping("/payments")
public class PaymentController {
	@Autowired
	private PaymentService paymentService;
	
	@Autowired
	private SaleService saleService;

	@GetMapping
	public String payments(Model model,HttpSession session) {
		
		Boolean isLogged = (Boolean) session.getAttribute("isLogged");
		if (isLogged != null && isLogged) {
			model.addAttribute("payment", new Payment());
			model.addAttribute("paymentList", paymentService.getAllPayments());
			model.addAttribute("invoices", saleService.getSales());
			return "payments";
		} else {
			return "redirect:/";
		}
	}

	@PostMapping("/save")
	public String savePayment(@ModelAttribute("payment") Payment payment) {
		paymentService.storePayment(payment);
		return "redirect:/payments";
	}

	@GetMapping("/edit/{id}")
	public String editPayment(@PathVariable Integer id, Model model) {
		Payment payment = paymentService.getPaymentById(id);
		if (payment != null) {
			model.addAttribute("payment", payment);
			model.addAttribute("paymentList", paymentService.getAllPayments());
			model.addAttribute("invoices", saleService.getSales());

			return "payments";
		}else {
			return "redirect:/payments";
		}
	}
	
	@GetMapping("/delete/{id}")
	public String deletePayment(@PathVariable Integer id) {
		paymentService.removePaymentById(id);
		return "redirect:/payments";
	}
}
