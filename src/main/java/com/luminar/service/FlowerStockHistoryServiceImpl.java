package com.luminar.service;

import java.time.LocalDate;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.luminar.entity.FlowerStock;
import com.luminar.entity.FlowerStockHistory;
import com.luminar.repository.FlowerStockHistoryRepository;

@Service
public class FlowerStockHistoryServiceImpl implements FlowerStockHistoryService {
	@Autowired
	private FlowerStockHistoryRepository flowerStockHistoryRepository;

	@Override
	public void storeStockHistory(FlowerStock flowerStock) {
		FlowerStockHistory flowerStockHistory = new FlowerStockHistory();
		flowerStockHistory.setFlowerStockId(flowerStock.getFlowerStockId());
		flowerStockHistory.setStockDate(LocalDate.now());
		flowerStockHistory.setStockPerDate(flowerStock.getFlowerQuantity());
		flowerStockHistoryRepository.save(flowerStockHistory);
	}

	@Override
	public void deleteStockHistoryByFlowerStockId(Integer flowerStockId) {
	    flowerStockHistoryRepository.deleteByFlowerStockId(flowerStockId);

		
	}

	

}
