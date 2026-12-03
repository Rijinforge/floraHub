package com.luminar.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.luminar.entity.Sale;
import com.luminar.repository.SaleRepository;

@Service
public class SaleServiceImpl implements SaleService {
	@Autowired
	private SaleRepository saleRepository;

	@Override
	public void storeSale(Sale sale) {
		if (sale.getSaleId() == null) {
			saleRepository.save(sale);
		} else {
			Sale updateSale = saleRepository.findById(sale.getSaleId()).get();
			updateSale.setCustomerId(sale.getCustomerId());
			updateSale.setInvoiceNo(sale.getInvoiceNo());
			updateSale.setSaleDate(sale.getSaleDate());
			updateSale.setTotalAmount(sale.getTotalAmount());
			updateSale.setSaleStatus(sale.getSaleStatus());
			saleRepository.save(updateSale);
		}

	}

	@Override
	public List<Sale> getSales() {

		return saleRepository.findAll();
	}

	@Override
	public Sale getSaleById(Integer id) {

		return saleRepository.findById(id).orElse(null);
	}

	@Override
	public void removeSaleById(Integer id) {

		saleRepository.deleteById(id);
	}

	@Override
	public void updateSaleAmount(Sale sale) {
		Sale updateSale = saleRepository.findById(sale.getSaleId()).get();
		updateSale.setTotalAmount(sale.getTotalAmount());
		saleRepository.save(updateSale);
		
	}

	@Override
	public Double getTotalSaleAmount() {
		return saleRepository.getTotalSaleAmount();
	}

	@Override
	public Integer getTotalSales() {
		return saleRepository.getTotalSales();

	}

	@Override
	public List<Sale> getRecentSales() {
		
		return saleRepository.getRecentSales();

	}

}
