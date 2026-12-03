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
@Table(name="sale_items")
public class SaleItem {
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	@Column(name="sale_item_id")
	private Integer saleItemId;
	
	@Column(name="sale_id")
	private Integer saleId;
	
	@ManyToOne(fetch=FetchType.LAZY)
	@JoinColumn(name="sale_id",insertable=false,updatable=false)
	private Sale sale;
	
	@Column(name="flower_id")
	private Integer flowerId;
	
	@ManyToOne(fetch=FetchType.LAZY)
	@JoinColumn(name="flower_id",insertable=false,updatable=false)
	private Flower flower;
	
	@Column(name="flower_rate")
	private Double flowerRate;
	
	@Column(name="sale_quantity")
	private Float saleQuantity;

	@Column(name="sale_amount")
	private Double saleAmount;

	public SaleItem() {}

	public Integer getSaleItemId() {
		return saleItemId;
	}

	public void setSaleItemId(Integer saleItemId) {
		this.saleItemId = saleItemId;
	}

	public Integer getSaleId() {
		return saleId;
	}

	public void setSaleId(Integer saleId) {
		this.saleId = saleId;
	}

	public Sale getSale() {
		return sale;
	}

	public void setSale(Sale sale) {
		this.sale = sale;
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

	public Double getFlowerRate() {
		return flowerRate;
	}

	public void setFlowerRate(Double flowerRate) {
		this.flowerRate = flowerRate;
	}

	public Float getSaleQuantity() {
		return saleQuantity;
	}

	public void setSaleQuantity(Float saleQuantity) {
		this.saleQuantity = saleQuantity;
	}

	public Double getSaleAmount() {
		return saleAmount;
	}

	public void setSaleAmount(Double saleAmount) {
		this.saleAmount = saleAmount;
	}
	
	

	
	
	
	
	

}
