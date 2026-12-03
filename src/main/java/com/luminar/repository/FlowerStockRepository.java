package com.luminar.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.luminar.entity.FlowerStock;

public interface FlowerStockRepository extends JpaRepository<FlowerStock,Integer> {
    Optional<FlowerStock> findByFlowerId(Integer id);
    @Query(value="SELECT * from flower_stocks WHERE flower_quantity < 3",nativeQuery = true)
    List<FlowerStock> findLowStockFlowers();
    boolean existsByFlowerId(Integer flowerId);
}
