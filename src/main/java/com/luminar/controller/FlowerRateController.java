package com.luminar.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.luminar.entity.FlowerRate;
import com.luminar.service.FlowerRateService;
import com.luminar.service.FlowerService;

import jakarta.servlet.http.HttpSession;

@Controller
@RequestMapping("/flower-rates")
public class FlowerRateController {
	@Autowired
	private FlowerRateService flowerRateService;

	@Autowired
	private FlowerService flowerService;

	@GetMapping
	public String flowerRates(Model model,HttpSession session) {
		
		Boolean isLogged = (Boolean) session.getAttribute("isLogged");
		if (isLogged != null && isLogged) {
			model.addAttribute("flowerRateLists", flowerRateService.getAllFlowerRates());
			model.addAttribute("flowerRateForm", new FlowerRate());
			model.addAttribute("flowers", flowerService.getAllFlowers());
			return "flower-rates";
		} else {
			return "redirect:/";
		}
	}
	
	@PostMapping("/save")
	public String saveFlowerRate(@ModelAttribute("flowerRateForm") FlowerRate flowerRate) {
	
	
		flowerRateService.storeFlowerRate(flowerRate);
		return "redirect:/flower-rates";
	}
	
	@GetMapping("/edit/{id}")
	public String editFlowerRate(@PathVariable Integer id,Model model) {
		FlowerRate flowerRate = flowerRateService.getFlowerRateById(id);
		if(flowerRate == null) {
			return "redirect:/flower-rates";
		}else {
			model.addAttribute("flowerRateLists", flowerRateService.getAllFlowerRates());
			model.addAttribute("flowerRateForm", flowerRate);
			model.addAttribute("flowers", flowerService.getAllFlowers());
			return "flower-rates";
		}
	}
	
	@GetMapping("/delete/{id}")
	public String deleteFlowerRateById(@PathVariable Integer id) {
		flowerRateService.removeFlowerRateById(id);
		return "redirect:/flower-rates";
	}
}
