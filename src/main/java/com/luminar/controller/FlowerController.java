package com.luminar.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.luminar.entity.Flower;
import com.luminar.service.FlowerService;

import jakarta.servlet.http.HttpSession;

@Controller
@RequestMapping("/flowers")
public class FlowerController {
	@Autowired
	private FlowerService flowerService;
	
	@GetMapping
	public String flowers(Model model,HttpSession session) {
		
		Boolean isLogged = (Boolean) session.getAttribute("isLogged");
		if (isLogged != null && isLogged) {
			model.addAttribute("flowersList",flowerService.getAllFlowers());
			model.addAttribute("flower",new Flower());
			return "flowers";
		} else {
			return "redirect:/";
		}
	}
	
	@PostMapping("/save")
	public String saveFlower(@ModelAttribute("flower") Flower flower) {
		flowerService.storeFlower(flower);
		return "redirect:/flowers";
	}
	
	@GetMapping("/edit/{id}")
	public String editFlower(@PathVariable Integer id,Model model) {
		Flower flower = flowerService.getFlowerById(id);
		if(flower == null) {
			return "redirect:/flowers";
		}else {
			model.addAttribute("flowersList",flowerService.getAllFlowers());
			model.addAttribute("flower",flower);
			return "flowers";
		}
	}
	
	@GetMapping("/delete/{id}")
	public String deleteFlower(@PathVariable Integer id) {
		flowerService.removeFlowerById(id);
		return "redirect:/flowers";
	}
}
