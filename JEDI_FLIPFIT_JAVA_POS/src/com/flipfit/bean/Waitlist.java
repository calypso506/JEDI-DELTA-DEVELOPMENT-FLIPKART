package com.flipfit.bean;

public class Waitlist {
	
	private int waitistID;
	private int slotID;

	public Waitlist() {
		// TODO Auto-generated constructor stub
	}

	public Waitlist(int waitistID, int slotID) {
		super();
		this.waitistID = waitistID;
		this.slotID = slotID;
	}

	public int getWaitistID() {
		return waitistID;
	}

	public void setWaitistID(int waitistID) {
		this.waitistID = waitistID;
	}

	public int getSlotID() {
		return slotID;
	}

	public void setSlotID(int slotID) {
		this.slotID = slotID;
	}
	
	

}
