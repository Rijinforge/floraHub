package com.luminar.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.luminar.entity.Flower;
import com.luminar.repository.FlowerRateRepository;
import com.luminar.repository.FlowerRepository;
import com.luminar.repository.FlowerStockRepository;
import com.luminar.repository.SaleItemRepository;

@Service
public class FlowerServiceImpl implements FlowerService {
	@Autowired
	private FlowerRepository flowerRepository;

	@Autowired
	private FlowerRateRepository flowerRateRepository;

	@Autowired
	private FlowerStockRepository flowerStockRepository;

	@Autowired
	private SaleItemRepository saleItemRepository;

	@Override
	public List<Flower> getAllFlowers() {
		return flowerRepository.findAll();
	}

	@Override
	public void storeFlower(Flower flower) {
		if (flower.getFlowerId() == null) {
			flowerRepository.save(flower);
		} else {
			Flower updateFLower = flowerRepository.findById(flower.getFlowerId()).get();
			updateFLower.setFlowerName(flower.getFlowerName());
			flowerRepository.save(updateFLower);
		}

	}

	@Override
	public Flower getFlowerById(Integer flowerId) {

		return flowerRepository.findById(flowerId).orElse(null);
	}

	@Override
	public void removeFlowerById(Integer flowerId) {
		boolean hasRate = flowerRateRepository.existsByFlowerId(flowerId);
		boolean hasStock = flowerStockRepository.existsByFlowerId(flowerId);
		boolean hasSale = saleItemRepository.existsByFlowerId(flowerId);
		if (!hasRate && !hasStock && !hasSale) {

			flowerRepository.deleteById(flowerId);

		}

	}

}
