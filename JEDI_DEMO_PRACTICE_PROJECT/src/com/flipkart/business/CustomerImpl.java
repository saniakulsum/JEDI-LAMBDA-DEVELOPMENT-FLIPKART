package com.flipkart.business;



public class CustomerImpl implements Customerinterface{

	@Override
	public void createCustomer() {
		// TODO Auto-generated method stub
		System.out.println("the create customer method");
	}

	@Override
	public boolean deleteCustomer(int id) {
		// TODO Auto-generated method stub
		System.out.println("teh delete by id methods--->"+id);
		return true;
	}

	@Override
	public boolean updateCustomer(int id) {
		// TODO Auto-generated method stub
		System.out.println("update by id--->"+id);
		return true;
	}

	@Override
	public void listCustomer() {
		// TODO Auto-generated method stub
		System.out.println("list of customers");	
	}

}
