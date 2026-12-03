package com.luminar.service;

import java.time.LocalDate;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.luminar.entity.FlowerRate;
import com.luminar.repository.FlowerRateRepository;

@Service
public class FlowerRateServiceImpl implements FlowerRateService{
	@Autowired 
	private FlowerRateRepository flowerRateRepository;
	
	@Override
	public List<FlowerRate> getAllFlowerRates() {
		
		return flowerRateRepository.findAllByOrderByFlowerRateIdDesc();
	}

	@Override
	public void storeFlowerRate(FlowerRate flowerRate) {
		if(flowerRate.getFlowerRateId() == null) {
			flowerRate.setFlowerRateDate(LocalDate.now());
			flowerRateRepository.save(flowerRate);
		}else {
			FlowerRate updateFlowerRate = flowerRateRepository.findById(flowerRate.getFlowerRateId()).get();
			updateFlowerRate.setFlowerId(flowerRate.getFlowerId());
			updateFlowerRate.setFlowerRate(flowerRate.getFlowerRate());
			flowerRateRepository.save(updateFlowerRate);
		}
		
	}

	@Override
	public FlowerRate getFlowerRateById(Integer id) {
		
		return flowerRateRepository.findById(id).orElse(null);
	}

	@Override
	public void removeFlowerRateById(Integer id) {
		flowerRateRepository.deleteById(id);
		
	}

	@Override
	public FlowerRate getLatestFlowerRateByFlowerId(Integer id) {
		
		return flowerRateRepository.findLatestRateByFlowerId(id);
	}

}
