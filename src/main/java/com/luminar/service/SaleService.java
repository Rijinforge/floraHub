package com.luminar.service;

import java.util.List;

import com.luminar.entity.Sale;

public interface SaleService {
	public void storeSale(Sale sale);
	public List<Sale> getSales();
	public Sale getSaleById(Integer id);
	public void removeSaleById(Integer id);
	public void updateSaleAmount(Sale sale);
	public Double getTotalSaleAmount();
	public Integer getTotalSales();
	public List<Sale> getRecentSales();


}
	