package com.flipkart.bean;

public class Customer {
	private int CustomerId;
	public int getCustomerId() {
		return CustomerId;
	}
	public void setCustomerId(int customerId) {
		CustomerId = customerId;
	}
	public String getCustomername() {
		return Customername;
	}
	public void setCustomername(String customername) {
		Customername = customername;
	}
	public String getCustomeraddress() {
		return Customeraddress;
	}
	public void setCustomeraddress(String customeraddress) {
		Customeraddress = customeraddress;
	}
	private String Customername;
	private String Customeraddress;
}
