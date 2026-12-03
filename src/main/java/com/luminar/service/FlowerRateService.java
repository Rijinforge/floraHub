package com.luminar.service;

import java.util.List;

import com.luminar.entity.FlowerRate;

public interface FlowerRateService {
	public List<FlowerRate> getAllFlowerRates();
	public void storeFlowerRate(FlowerRate flowerRate);
	public FlowerRate getFlowerRateById(Integer id);
	public void removeFlowerRateById(Integer id);
	public FlowerRate getLatestFlowerRateByFlowerId(Integer id);
}
