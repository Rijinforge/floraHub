package com.luminar.service;

import java.util.List;

import com.luminar.entity.SaleItem;

public interface SaleItemService {
	public void storeSaleItem(SaleItem saleItem);

	public List<SaleItem> getAllSaleItems();

	public void removeSaleItemById(Integer id);

	public SaleItem getSaleItemById(Integer id);
	
	public Double getTotalSaleAmountbySaleId(Integer saleId);

}
