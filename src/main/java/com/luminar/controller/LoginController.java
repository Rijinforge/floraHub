package com.luminar.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import com.luminar.entity.Admin;
import com.luminar.entity.FlowerStock;
import com.luminar.entity.Sale;
import com.luminar.service.AdminService;
import com.luminar.service.CustomerService;
import com.luminar.service.FlowerStockService;
import com.luminar.service.SaleService;

import jakarta.servlet.http.HttpSession;

@Controller
public class LoginController {

	@Autowired
	private AdminService adminService;

	@Autowired
	private SaleService saleService;

	@Autowired
	private CustomerService customerService;

	@Autowired
	private FlowerStockService flowerStockService;

	@GetMapping("/")
	public String login(Model model) {
		model.addAttribute("admin", new Admin());
		return "login";
	}

	@PostMapping("/login")
	public String logged(@ModelAttribute("admin") Admin admin, HttpSession session) {
		boolean isLogged = adminService.adminLogin(admin);
		if (isLogged) {
			session.setAttribute("isLogged", true);
			return "redirect:/dashboard";
		} else {
			return "redirect:/";
		}
	}

	@GetMapping("/dashboard")
	public String dashboard(Model model, HttpSession session) {
		Boolean isLogged = (Boolean) session.getAttribute("isLogged");
		if (isLogged != null && isLogged) {
			Double totalSaleAmount = saleService.getTotalSaleAmount();
			Integer totalSales = saleService.getTotalSales();
			Integer totalCustomers = customerService.getTotalCustomers();
			List<FlowerStock> lowStockFlowers = flowerStockService.getLowStockFlowers();
			List<Sale> recentSaleList = saleService.getRecentSales();
			model.addAttribute("totalSaleAmount", totalSaleAmount);
			model.addAttribute("totalSales", totalSales);
			model.addAttribute("totalCustomers", totalCustomers);
			model.addAttribute("lowStockFlowers", lowStockFlowers);
			model.addAttribute("recentSaleList", recentSaleList);

			return "dashboard";
		} else {
			return "redirect:/";
		}
	}

	@GetMapping("/logout")
	public String logout(HttpSession session) {
		session.invalidate();
		return "redirect:/";
	}
}
