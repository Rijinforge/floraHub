package com.luminar.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name="flower_stocks")
public class FlowerStock {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "flower_stock_id")
	private Integer flowerStockId;
	
	@Column(name="flower_id")
	private Integer flowerId;
	
	@ManyToOne(fetch=FetchType.LAZY)
	@JoinColumn(name="flower_id",insertable=false,updatable=false)
	private Flower flower;
	
	@Column(name="flower_quantity")
	private Float flowerQuantity;
	
	public FlowerStock() {}

	public Integer getFlowerStockId() {
		return flowerStockId;
	}

	public void setFlowerStockId(Integer flowerStockId) {
		this.flowerStockId = flowerStockId;
	}

	public Integer getFlowerId() {
		return flowerId;
	}

	public void setFlowerId(Integer flowerId) {
		this.flowerId = flowerId;
	}

	public Flower getFlower() {
		return flower;
	}

	public void setFlower(Flower flower) {
		this.flower = flower;
	}

	public Float getFlowerQuantity() {
		return flowerQuantity;
	}

	public void setFlowerQuantity(Float flowerQuantity) {
		this.flowerQuantity = flowerQuantity;
	}
	
	


}
