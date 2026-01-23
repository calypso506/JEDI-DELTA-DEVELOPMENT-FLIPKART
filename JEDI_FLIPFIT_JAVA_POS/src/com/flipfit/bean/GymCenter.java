package com.flipfit.bean;

import java.util.List;

public class GymCenter {

	private int centreid;
	private int ownerid;
	private List<Slot>slots;
	private int capacity;
	private boolean approved;
	private String city;
	private String state;
	private int pincode;
	
	public GymCenter() {}

	public GymCenter(int centreid, int ownerid, List<Slot> slots, int capacity, boolean approved, String city,
			String state, int pincode) {
		super();
		this.centreid = centreid;
		this.ownerid = ownerid;
		this.slots = slots;
		this.capacity = capacity;
		this.approved = approved;
		this.city = city;
		this.state = state;
		this.pincode = pincode;
	}

	public int getCentreid() {
		return centreid;
	}

	public void setCentreid(int centreid) {
		this.centreid = centreid;
	}

	public int getOwnerid() {
		return ownerid;
	}

	public void setOwnerid(int ownerid) {
		this.ownerid = ownerid;
	}

	public List<Slot> getSlots() {
		return slots;
	}

	public void setSlots(List<Slot> slots) {
		this.slots = slots;
	}

	public int getCapacity() {
		return capacity;
	}

	public void setCapacity(int capacity) {
		this.capacity = capacity;
	}

	public boolean isApproved() {
		return approved;
	}

	public void setApproved(boolean approved) {
		this.approved = approved;
	}

	public String getCity() {
		return city;
	}

	public void setCity(String city) {
		this.city = city;
	}

	public String getState() {
		return state;
	}

	public void setState(String state) {
		this.state = state;
	}

	public int getPincode() {
		return pincode;
	}

	public void setPincode(int pincode) {
		this.pincode = pincode;
	}
	
	

}
