package com.luminar.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.luminar.entity.FlowerRate;
import com.luminar.service.FlowerRateService;

@RestController
@RequestMapping("/api")
public class FlowerRateApiController {
	@Autowired
	private FlowerRateService flowerRateService;

	@GetMapping("/flower-rate/{id}")
	public Double getFlowerRateById(@PathVariable Integer id) {

		FlowerRate flowerRate = flowerRateService.getLatestFlowerRateByFlowerId(id);
		if(flowerRate != null) {
			return flowerRate.getFlowerRate();

		}
		return 0.0;

	}
}
