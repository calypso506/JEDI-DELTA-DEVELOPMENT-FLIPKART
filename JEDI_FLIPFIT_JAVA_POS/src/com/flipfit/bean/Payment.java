package com.flipfit.bean;

public class Payment {
	
	private String paymentID;
	private int bookingID;
	private int userID;
	private double amount;
	private String status;
	private String transactionID;
	

	public Payment() {
		// TODO Auto-generated constructor stub
	}


	public Payment(String paymentID, int bookingID, int userID, double amount, String status, String transactionID) {
		super();
		this.paymentID = paymentID;
		this.bookingID = bookingID;
		this.userID = userID;
		this.amount = amount;
		this.status = status;
		this.transactionID = transactionID;
	}


	public String getPaymentID() {
		return paymentID;
	}


	public int getBookingID() {
		return bookingID;
	}


	public int getUserID() {
		return userID;
	}


	public double getAmount() {
		return amount;
	}


	public String getStatus() {
		return status;
	}


	public String getTransactionID() {
		return transactionID;
	}
  
}
