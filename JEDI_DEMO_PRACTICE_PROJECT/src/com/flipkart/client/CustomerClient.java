package com.flipkart.client;

import com.flipkart.business.Customerinterface;
import com.flipkart.business.CustomerImpl;


public class CustomerClient {
	public static void main(String[] args) {
		Customerinterface customer =new CustomerImpl();
		customer.createCustomer();
		customer.listCustomer();
		System.out.println("update customer--->"+customer.updateCustomer(101));
		System.out.println("delete customer--->"+customer.deleteCustomer(101));
	}
}
