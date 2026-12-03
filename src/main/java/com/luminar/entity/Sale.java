package com.luminar.entity;

import java.time.LocalDate;

import org.springframework.format.annotation.DateTimeFormat;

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
@Table(name="sales")
public class Sale {
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	@Column(name="sale_id")
	private Integer saleId;
	
	@Column(name="customer_id")
	private Integer customerId;
	
	@ManyToOne(fetch=FetchType.LAZY)
	@JoinColumn(name="customer_id",insertable=false,updatable=false)
	private Customer customer;
	
	@Column(name="invoice_no")
	private String invoiceNo;
	
	@Column(name="sale_date")
	@DateTimeFormat(pattern = "yyyy-MM-dd")
	private LocalDate saleDate;
	
	@Column(name="total_amount")
	private Double totalAmount;
	
	@Column(name="sale_status")
	private String saleStatus;
	
	public Sale() {}

	public Integer getSaleId() {
		return saleId;
	}

	public void setSaleId(Integer saleId) {
		this.saleId = saleId;
	}

	public Integer getCustomerId() {
		return customerId;
	}

	public void setCustomerId(Integer customerId) {
		this.customerId = customerId;
	}

	public Customer getCustomer() {
		return customer;
	}

	public void setCustomer(Customer customer) {
		this.customer = customer;
	}

	public String getInvoiceNo() {
		return invoiceNo;
	}

	public void setInvoiceNo(String invoiceNo) {
		this.invoiceNo = invoiceNo;
	}

	public LocalDate getSaleDate() {
		return saleDate;
	}

	public void setSaleDate(LocalDate saleDate) {
		this.saleDate = saleDate;
	}

	public Double getTotalAmount() {
		return totalAmount;
	}

	public void setTotalAmount(Double totalAmount) {
		this.totalAmount = totalAmount;
	}

	public String getSaleStatus() {
		return saleStatus;
	}

	public void setSaleStatus(String saleStatus) {
		this.saleStatus = saleStatus;
	}

	@Override
	public String toString() {
		return "Sale [saleId=" + saleId + ", customerId=" + customerId + ", customer=" + customer + ", invoiceNo="
				+ invoiceNo + ", saleDate=" + saleDate + ", totalAmount=" + totalAmount + ", saleStatus=" + saleStatus
				+ "]";
	}
	

}
