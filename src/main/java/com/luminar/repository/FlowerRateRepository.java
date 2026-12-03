package com.luminar.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.luminar.entity.FlowerRate;

public interface FlowerRateRepository extends JpaRepository<FlowerRate,Integer> {
	public List<FlowerRate> findAllByOrderByFlowerRateIdDesc();
	
	@Query(value="SELECT * FROM flower_rates WHERE flower_id = ?1 ORDER BY flower_rate_id DESC LIMIT 1",nativeQuery = true)
	public FlowerRate findLatestRateByFlowerId(Integer id);
	
	boolean existsByFlowerId(Integer flowerId);
}
