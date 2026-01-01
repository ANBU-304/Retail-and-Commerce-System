package com.wipro.retail.bean;
import java.util.Date;
public class RetailBean {

	private String recordId;
    private String customerName;
    private String productName;
    private Date purchaseDate;
    private int quantity;
    private double price;
    private String remarks;
    
	public String getRecordId() {
		return recordId;
	}
	public void setrecordId(String recordId) {
		this.recordId = recordId;
	}
	public String getCustomerName() {
		return customerName;
	}
	public void setCustomerName(String customerName) {
		this.customerName = customerName;
	}
	public String getProductName() {
		return productName;
	}
	public void setProductName(String productName) {
		this.productName = productName;
	}
	public Date getPurchaseDate() {
		return purchaseDate;
	}
	public void setPurchaseDate(Date purchaseDate) {
		this.purchaseDate = purchaseDate;
	}
	public int getQuantity() {
		return quantity;
	}
	public void setQuantity(int quantity) {
		this.quantity = quantity;
	}
	public double getPrice() {
		return price;
	}
	public void setPrice(double price) {
		this.price = price;
	}
	public String getRemarks() {
		return remarks;
	}
	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}
	public void setRecordId(String recordId) {
		this.recordId=recordId;
		
	}

	
    
}
