package com.luminar.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.luminar.entity.FlowerRate;
import com.luminar.entity.FlowerStock;
import com.luminar.entity.Sale;
import com.luminar.entity.SaleItem;
import com.luminar.repository.SaleItemRepository;

@Service
public class SaleItemServiceImpl implements SaleItemService {
	@Autowired
	private SaleItemRepository saleItemRepository;

	@Autowired
	private FlowerRateService flowerRateService;

	@Autowired
	private FlowerStockService flowerStockService;

	@Autowired
	private SaleService saleService;

	@Override
	public void storeSaleItem(SaleItem saleItem) {

		FlowerRate FlowerRate = flowerRateService.getLatestFlowerRateByFlowerId(saleItem.getFlowerId());
		saleItem.setFlowerRate(FlowerRate.getFlowerRate());
		Double saletotalAmount;
		if (saleItem.getSaleItemId() == null) {
			flowerStockService.updateFlowerStock(saleItem);
			saleItemRepository.save(saleItem);

		} else {
			SaleItem updateSaleItem = saleItemRepository.findById(saleItem.getSaleItemId()).get();

			FlowerStock stock = flowerStockService.getFlowerStockByFlowerId(updateSaleItem.getFlowerId());
			stock.setFlowerQuantity(
					stock.getFlowerQuantity() + (updateSaleItem.getSaleQuantity() - saleItem.getSaleQuantity()));
			flowerStockService.storeFlowerStock(stock);
			updateSaleItem.setFlowerId(saleItem.getFlowerId());
			updateSaleItem.setFlowerRate(saleItem.getFlowerRate());
			updateSaleItem.setSaleAmount(saleItem.getSaleAmount());
			updateSaleItem.setSaleId(saleItem.getSaleId());
			updateSaleItem.setSaleQuantity(saleItem.getSaleQuantity());
			saleItemRepository.save(updateSaleItem);
		}

		saletotalAmount = getTotalSaleAmountbySaleId(saleItem.getSaleId());

		Sale sale = saleService.getSaleById(saleItem.getSaleId());
		sale.setTotalAmount(saletotalAmount);
		saleService.updateSaleAmount(sale);

	}

	@Override
	public List<SaleItem> getAllSaleItems() {

		return saleItemRepository.findAll();
	}

	@Override
	public void removeSaleItemById(Integer id) {
		SaleItem deleteSaleItem = saleItemRepository.findById(id).get();

		FlowerStock stock = flowerStockService.getFlowerStockByFlowerId(deleteSaleItem.getFlowerId());
		stock.setFlowerQuantity(stock.getFlowerQuantity() + deleteSaleItem.getSaleQuantity());
		flowerStockService.storeFlowerStock(stock);
		saleItemRepository.deleteById(id);

	}

	@Override
	public SaleItem getSaleItemById(Integer id) {

		return saleItemRepository.findById(id).orElse(null);
	}

	@Override
	public Double getTotalSaleAmountbySaleId(Integer saleId) {

		return saleItemRepository.getTotalSaleAmountByItemId(saleId);
	}

}
