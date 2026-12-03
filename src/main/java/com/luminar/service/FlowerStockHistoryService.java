package com.luminar.service;

import com.luminar.entity.FlowerStock;

public interface FlowerStockHistoryService {
	public void storeStockHistory(FlowerStock flowerStock);
	public void deleteStockHistoryByFlowerStockId(Integer flowerStockId);
}
