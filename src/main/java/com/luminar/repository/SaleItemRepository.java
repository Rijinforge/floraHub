package com.luminar.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.luminar.entity.SaleItem;

public interface SaleItemRepository extends JpaRepository<SaleItem,Integer>{

    @Query(value = "SELECT SUM(sale_amount) FROM sale_items WHERE sale_id = ?1", nativeQuery = true)
    Double getTotalSaleAmountByItemId(Integer saleItemId); 
    boolean existsByFlowerId(Integer flowerId);
}
