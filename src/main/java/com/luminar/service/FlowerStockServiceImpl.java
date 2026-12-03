package com.luminar.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.luminar.entity.FlowerStock;
import com.luminar.entity.SaleItem;
import com.luminar.repository.FlowerStockRepository;

@Service
public class FlowerStockServiceImpl implements FlowerStockService {

	@Autowired
	private FlowerStockRepository flowerStockRepository;

	@Autowired
	private FlowerStockHistoryService flowerStockHistoryService;

	@Override
	public List<FlowerStock> getAllFlowerStocks() {

		return flowerStockRepository.findAll();
	}

	@Override
	@Transactional
	public void storeFlowerStock(FlowerStock flowerStock) {
		boolean flowerStockExist = checkFlowerStockExistByFlowerId(flowerStock.getFlowerId());
		if (flowerStock.getFlowerStockId() == null && !flowerStockExist) {
			FlowerStock newFlowerStock = flowerStockRepository.save(flowerStock);
			flowerStockHistoryService.storeStockHistory(newFlowerStock);
		} else if (flowerStock.getFlowerStockId() == null && flowerStockExist) {
			FlowerStock existingStock = flowerStockRepository.findByFlowerId(flowerStock.getFlowerId()).get();
			existingStock.setFlowerQuantity(existingStock.getFlowerQuantity() + flowerStock.getFlowerQuantity());
			FlowerStock updatedStock = flowerStockRepository.save(existingStock);
			flowerStockHistoryService.storeStockHistory(updatedStock);
		} else {
			
			FlowerStock updateFlowerStock = flowerStockRepository.findById(flowerStock.getFlowerStockId()).get();
			updateFlowerStock.setFlowerId(flowerStock.getFlowerId());
			updateFlowerStock.setFlowerQuantity(flowerStock.getFlowerQuantity());
	        FlowerStock updatedStock = flowerStockRepository.save(updateFlowerStock);
			flowerStockHistoryService.storeStockHistory(updatedStock);
		}
		
	}

	@Override
	public boolean checkFlowerStockExistByFlowerId(Integer flowerId) {

		return flowerStockRepository.findByFlowerId(flowerId).isPresent();
	}

	

	@Override
	public FlowerStock getFlowerStockById(Integer id) {

		return flowerStockRepository.findById(id).orElse(null);
	}

	@Override
	@Transactional
	public void removeFlowerStockById(Integer id) {
		FlowerStock stock = flowerStockRepository.findById(id).orElse(null);
		if(stock != null) {
			flowerStockHistoryService.deleteStockHistoryByFlowerStockId(id);
			flowerStockRepository.deleteById(id);
		}
		
		
	}

	@Override
	public boolean checkStockFlower(SaleItem saleItem) {
		FlowerStock flowerStock = flowerStockRepository.findByFlowerId(saleItem.getFlowerId()).orElse(null);
		if(flowerStock != null) {
			return flowerStock.getFlowerQuantity() > saleItem.getSaleQuantity();
		}
		return false;
	}

	@Override
	public void updateFlowerStock(SaleItem saleItem) {
		FlowerStock flowerStock = flowerStockRepository.findByFlowerId(saleItem.getFlowerId()).orElse(null);
		if(flowerStock != null) {
			flowerStock.setFlowerQuantity(flowerStock.getFlowerQuantity() - saleItem.getSaleQuantity());
			flowerStockRepository.save(flowerStock);
		}
		
	}

	@Override
	public FlowerStock getFlowerStockByFlowerId(Integer id) {
		return flowerStockRepository.findByFlowerId(id).orElse(null);
	}

	@Override
	public List<FlowerStock> getLowStockFlowers() {
		
		return flowerStockRepository.findLowStockFlowers();
	}
}
