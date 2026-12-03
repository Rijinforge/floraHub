package com.luminar.entity;

import java.time.LocalDate;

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
@Table(name="flower_stock_histories")
public class FlowerStockHistory {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "flower_stock_history_id")
	private Integer flowerStockHistoryId;
	
	@Column(name = "stock_date")
	private LocalDate stockDate;
	
	@Column(name = "stock_per_date")
	private Float stockPerDate;
	
	@Column(name="flower_stock_id")
	private Integer flowerStockId;
	
	@ManyToOne(fetch=FetchType.LAZY)
	@JoinColumn(name="flower_stock_id",insertable=false,updatable=false)
	private FlowerStock flowerStock;
	
	public FlowerStockHistory() {}

	public Integer getFlowerStockHistoryId() {
		return flowerStockHistoryId;
	}

	public void setFlowerStockHistoryId(Integer flowerStockHistoryId) {
		this.flowerStockHistoryId = flowerStockHistoryId;
	}

	public LocalDate getStockDate() {
		return stockDate;
	}

	public void setStockDate(LocalDate stockDate) {
		this.stockDate = stockDate;
	}

	public Float getStockPerDate() {
		return stockPerDate;
	}

	public void setStockPerDate(Float stockPerDate) {
		this.stockPerDate = stockPerDate;
	}

	public Integer getFlowerStockId() {
		return flowerStockId;
	}

	public void setFlowerStockId(Integer flowerStockId) {
		this.flowerStockId = flowerStockId;
	}

	public FlowerStock getFlowerStock() {
		return flowerStock;
	}

	public void setFlowerStock(FlowerStock flowerStock) {
		this.flowerStock = flowerStock;
	}
	
}
