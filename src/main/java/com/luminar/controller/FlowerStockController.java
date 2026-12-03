package com.luminar.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.luminar.entity.FlowerStock;
import com.luminar.service.FlowerService;
import com.luminar.service.FlowerStockService;

import jakarta.servlet.http.HttpSession;

@Controller
@RequestMapping("/flower-stocks")
public class FlowerStockController {
	@Autowired
	private FlowerStockService flowerStockService;

	@Autowired
	private FlowerService flowerService;

	@GetMapping()
	public String flowerStocks(Model model,HttpSession session) {
		
		Boolean isLogged = (Boolean) session.getAttribute("isLogged");
		if (isLogged != null && isLogged) {
			model.addAttribute("flowerStock", new FlowerStock());
			model.addAttribute("flowerStockLists", flowerStockService.getAllFlowerStocks());
			model.addAttribute("flowers", flowerService.getAllFlowers());
			return "flower-stocks";
		} else {
			return "redirect:/";
		}
	}

	@PostMapping("/save")
	public String saveFlowerStock(@ModelAttribute("flowerStock") FlowerStock flowerStock) {
		flowerStockService.storeFlowerStock(flowerStock);
		return "redirect:/flower-stocks";
	}
	
	@GetMapping("/edit/{id}")
	public String editFlowerStocks(@PathVariable Integer id,Model model) {
		FlowerStock flowerStock = flowerStockService.getFlowerStockById(id);
		if(flowerStock != null) {
			model.addAttribute("flowerStock", flowerStock);
			model.addAttribute("flowerStockLists", flowerStockService.getAllFlowerStocks());
			model.addAttribute("flowers", flowerService.getAllFlowers());
			return "flower-stocks";
		}else {
			return "redirect:/flower-stocks";
		}
	}
	
	@GetMapping("/delete/{id}")
	public String deleteFlowerStock(@PathVariable Integer id) {
		flowerStockService.removeFlowerStockById(id);
		return "redirect:/flower-stocks";
	}
	

}
