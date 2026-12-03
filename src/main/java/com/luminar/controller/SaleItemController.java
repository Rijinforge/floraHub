package com.luminar.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.luminar.entity.SaleItem;
import com.luminar.service.FlowerService;
import com.luminar.service.FlowerStockService;
import com.luminar.service.SaleItemService;
import com.luminar.service.SaleService;

import jakarta.servlet.http.HttpSession;

@Controller
@RequestMapping("/sale-items")
public class SaleItemController {
	
	@Autowired
	private SaleItemService saleItemService;
	
	@Autowired
	private SaleService saleService;
	
	
	@Autowired
	private FlowerService flowerService;
	
	@Autowired
	private FlowerStockService flowerStockService;

	@GetMapping
	public String saleItem(Model model,HttpSession session) {
	
		Boolean isLogged = (Boolean) session.getAttribute("isLogged");
		if (isLogged != null && isLogged) {
			model.addAttribute("saleItem", new SaleItem());
			model.addAttribute("invoices", saleService.getSales());
			model.addAttribute("flowers", flowerService.getAllFlowers());
			model.addAttribute("saleItemList",saleItemService.getAllSaleItems());
			return "sale-items";
		} else {
			return "redirect:/";
		}
	}
	
	@PostMapping("/save")
	public String saveSaleItem(@ModelAttribute("saleItem") SaleItem saleItem) {
		boolean checkStock = flowerStockService.checkStockFlower(saleItem);
		if(checkStock) {
			saleItemService.storeSaleItem(saleItem);
			
		}
		return "redirect:/sale-items";
	}
	
	@GetMapping("/edit/{id}")
	public String editSaleItem(@PathVariable Integer id,Model model) {
		SaleItem saleItem = saleItemService.getSaleItemById(id);
		if(saleItem != null) {
			model.addAttribute("saleItem", saleItem);
			model.addAttribute("invoices", saleService.getSales());
			model.addAttribute("flowers", flowerService.getAllFlowers());
			model.addAttribute("saleItemList",saleItemService.getAllSaleItems());
			return "sale-items";
		}else {
			return "redirect:/sale-items";
		}
		
	}
	
	@GetMapping("/delete/{id}")
	public String deleteSaleItem(@PathVariable Integer id) {
		saleItemService.removeSaleItemById(id);
		return "redirect:/sale-items";
	}
}
