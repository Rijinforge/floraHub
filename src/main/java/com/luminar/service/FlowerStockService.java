package com.luminar.service;

import java.util.List;

import com.luminar.entity.FlowerStock;
import com.luminar.entity.SaleItem;

public interface FlowerStockService {
	public List<FlowerStock> getAllFlowerStocks();

	public boolean checkFlowerStockExistByFlowerId(Integer flowerId);

	public void storeFlowerStock(FlowerStock flowerStock);

	public FlowerStock getFlowerStockById(Integer id);

	public void removeFlowerStockById(Integer id);
	
	public boolean checkStockFlower(SaleItem saleItem);
	
	public void updateFlowerStock(SaleItem saleItem);
	
	public FlowerStock getFlowerStockByFlowerId(Integer id);
	
	public List<FlowerStock> getLowStockFlowers();

}
