package com.luminar.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.luminar.entity.Sale;

public interface SaleRepository extends JpaRepository<Sale, Integer> {
	@Query(value = "SELECT SUM(total_amount) FROM sales", nativeQuery = true)
	Double getTotalSaleAmount();
	
	@Query(value = "SELECT COUNT(sale_id) FROM sales", nativeQuery = true)
	Integer getTotalSales();

	@Query(value = "SELECT * FROM sales ORDER BY sale_id DESC LIMIT 3", nativeQuery = true)
	List<Sale> getRecentSales();
}
