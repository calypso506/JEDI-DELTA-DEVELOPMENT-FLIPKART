package com.flipfit.bean;

public class Customer extends User{

	private int paymentType;
	private String paymentInfo;
	
	public Customer() {
		super();
		// TODO Auto-generated constructor stub
	}
	public Customer(int userID, String fullName, String email, String password, long phoneNumber, String city,
			int pincode, String role, int paymentType, String paymentInfo) {
		super(userID, fullName, email, password, phoneNumber, city, pincode, role);
		this.paymentType = paymentType;
		this.paymentInfo = paymentInfo;
	}
	public int getPaymentType() {
		return paymentType;
	}
	public void setPaymentType(int paymentType) {
		this.paymentType = paymentType;
	}
	public String getPaymentInfo() {
		return paymentInfo;
	}
	public void setPaymentInfo(String paymentInfo) {
		this.paymentInfo = paymentInfo;
	}
	

}
