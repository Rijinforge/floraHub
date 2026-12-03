package com.luminar.service;

import java.util.List;

import com.luminar.entity.Flower;

public interface FlowerService {
	public List<Flower> getAllFlowers();
	public void storeFlower(Flower flower); 
	public Flower getFlowerById(Integer flowerId);
	public void removeFlowerById(Integer flowerId);
	
}
