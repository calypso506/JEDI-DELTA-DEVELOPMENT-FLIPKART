package com.flipfit.bean;

public class Slot {
	
	private int slotID;
	private int centerID;
	private int startTime;
	private int seatsAvailable;

	public Slot() {
		// TODO Auto-generated constructor stub
	}

	public Slot(int slotID, int centerID, int startTime, int seatsAvailable) {
		super();
		this.slotID = slotID;
		this.centerID = centerID;
		this.startTime = startTime;
		this.seatsAvailable = seatsAvailable;
	}

	public int getSlotID() {
		return slotID;
	}

	public void setSlotID(int slotID) {
		this.slotID = slotID;
	}

	public int getCenterID() {
		return centerID;
	}

	public void setCenterID(int centerID) {
		this.centerID = centerID;
	}

	public int getStartTime() {
		return startTime;
	}

	public void setStartTime(int startTime) {
		this.startTime = startTime;
	}

	public int getSeatsAvailable() {
		return seatsAvailable;
	}

	public void setSeatsAvailable(int seatsAvailable) {
		this.seatsAvailable = seatsAvailable;
	}
	

}
