package com.flipfit.bean;

public class Bookings {
	
	private int bookingID;
	private int userID;
	private int slotID;
	private boolean isDeleted;
	
	public Bookings() {
		// TODO Auto-generated constructor stub
	}

	public Bookings(int bookingID, int userID, int slotID, boolean isDeleted) {
		super();
		this.bookingID = bookingID;
		this.userID = userID;
		this.slotID = slotID;
		this.isDeleted = isDeleted;
	}

	public int getBookingID() {
		return bookingID;
	}

	public void setBookingID(int bookingID) {
		this.bookingID = bookingID;
	}

	public int getUserID() {
		return userID;
	}

	public void setUserID(int userID) {
		this.userID = userID;
	}

	public int getSlotID() {
		return slotID;
	}

	public void setSlotID(int slotID) {
		this.slotID = slotID;
	}

	public boolean isDeleted() {
		return isDeleted;
	}

	public void setDeleted(boolean isDeleted) {
		this.isDeleted = isDeleted;
	}

}
