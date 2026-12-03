package com.luminar.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.luminar.entity.FlowerStockHistory;

public interface FlowerStockHistoryRepository extends JpaRepository<FlowerStockHistory,Integer> {
	void deleteByFlowerStockId(Integer id);
}
