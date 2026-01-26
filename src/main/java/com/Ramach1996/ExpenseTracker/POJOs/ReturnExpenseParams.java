package com.Ramach1996.ExpenseTracker.POJOs;

public class ReturnExpenseParams {
	private long e_id;
	private String name;
	private String category;
	private String type;
	private double Amount;
	private String paymentStatus;
	private long pe_id;
	public long getE_id() {
		return e_id;
	}
	public void setE_id(long e_id) {
		this.e_id = e_id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getCategory() {
		return category;
	}
	public void setCategory(String category) {
		this.category = category;
	}
	public String getType() {
		return type;
	}
	public void setType(String type) {
		this.type = type;
	}
	public double getAmount() {
		return Amount;
	}
	public void setAmount(double amount) {
		Amount = amount;
	}
	public String getPaymentStatus() {
		return paymentStatus;
	}
	public void setPaymentStatus(String paymentStatus) {
		this.paymentStatus = paymentStatus;
	}
	public long getPe_id() {
		return pe_id;
	}
	public void setPe_id(long pe_id) {
		this.pe_id = pe_id;
	}
	
}
