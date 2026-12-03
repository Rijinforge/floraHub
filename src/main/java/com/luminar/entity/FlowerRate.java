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
@Table(name = "flower_rates")
public class FlowerRate {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "flower_rate_id")
	private Integer flowerRateId;
	
	@Column(name = "flower_id")
	private Integer flowerId;

    @ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "flower_id", insertable = false, updatable = false)
	private Flower flower;
	
	@Column(name = "flower_rate")
	private Double flowerRate;
	
	@Column(name = "flower_rate_date")
	private LocalDate flowerRateDate;

	public FlowerRate() {
	}

	public Integer getFlowerRateId() {
		return flowerRateId;
	}

	public void setFlowerRateId(Integer flowerRateId) {
		this.flowerRateId = flowerRateId;
	}

	public Integer getFlowerId() {
		return flowerId;
	}

	public void setFlowerId(Integer flowerId) {
		this.flowerId = flowerId;
	}

	public Double getFlowerRate() {
		return flowerRate;
	}

	public void setFlowerRate(Double flowerRate) {
		this.flowerRate = flowerRate;
	}

	public LocalDate getFlowerRateDate() {
		return flowerRateDate;
	}

	public void setFlowerRateDate(LocalDate flowerRateDate) {
		this.flowerRateDate = flowerRateDate;
	}

	public Flower getFlower() {
		return flower;
	}

	public void setFlower(Flower flower) {
		this.flower = flower;
	}

	

}
