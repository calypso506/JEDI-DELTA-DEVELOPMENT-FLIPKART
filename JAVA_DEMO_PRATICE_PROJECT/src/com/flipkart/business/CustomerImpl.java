package com.flipkart.business;

public class CustomerImpl implements CustomerInterface{

	@Override
	public void createCustomer() {
		// TODO Auto-generated method stub
		System.out.println("The Create customer method");
	}

	@Override
	public boolean deleteCustomer(int id) {
		// TODO Auto-generated method stub
		System.out.println("the delted by id Methids-->" +id);
		return true;
	}

	@Override
	public boolean updateCustomer(int id) {
		// TODO Auto-generated method stub
		System.out.println("update by id--->" +id);
		return true;
	}

	@Override
	public void listCustomer() {
		// TODO Auto-generated method stub
		System.out.println("list of cutsomers");
		
	}

}
