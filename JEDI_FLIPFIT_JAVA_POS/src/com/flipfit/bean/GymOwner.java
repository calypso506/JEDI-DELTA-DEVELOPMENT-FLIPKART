package com.flipfit.bean;

public class GymOwner extends User {
	private String PAN;
	private String aadhar;
	private String GSTIN;
	
	public GymOwner() {
		super();
	}

	public GymOwner(int userID, String fullName, String email, String password, long phoneNumber, String city,
			int pincode, String role, String PAN, String aadhar, String GSTIN) {
		super(userID, fullName, email, password, phoneNumber, city, pincode, role);
		// TODO Auto-generated constructor stub
		this.PAN = PAN;
		this.aadhar = aadhar;
		this.GSTIN = GSTIN;
	}

	public String getPAN() {
		return PAN;
	}

	public void setPAN(String pAN) {
		PAN = pAN;
	}

	public String getAadhar() {
		return aadhar;
	}

	public void setAadhar(String aadhar) {
		this.aadhar = aadhar;
	}

	public String getGSTIN() {
		return GSTIN;
	}

	public void setGSTIN(String gSTIN) {
		GSTIN = gSTIN;
	}
	
	
	
}
