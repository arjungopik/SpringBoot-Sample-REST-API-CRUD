package com.demo.demo.model;

public class CloudVendor {

    @Override
    public String toString() {
        return "CloudVendor{" +
                "vendorName='" + vendorName + '\'' +
                ", vendorId='" + vendorId + '\'' +
                ", vendotAddress='" + vendotAddress + '\'' +
                ", vendorPhoneNumber='" + vendorPhoneNumber + '\'' +
                '}';
    }

    public String vendorName;
    public String vendorId;
	public String vendotAddress;
	public String vendorPhoneNumber;
    public CloudVendor() {
    }
	public CloudVendor(String vendorName, String vendorId, String vendotAddress, String vendorPhoneNumber) {
		super();
		this.vendorName = vendorName;
		this.vendorId = vendorId;
		this.vendotAddress = vendotAddress;
		this.vendorPhoneNumber = vendorPhoneNumber;
	}
	
	public String getVendorName() {
		return vendorName;
	}
	public void setVendorName(String vendorName) {
		this.vendorName = vendorName;
	}
	public String getVendorId() {
		return vendorId;
	}
	public void setVendorId(String vendorId) {
		this.vendorId = vendorId;
	}
	public String getVendotAddress() {
		return vendotAddress;
	}
	public void setVendotAddress(String vendotAddress) {
		this.vendotAddress = vendotAddress;
	}
	public String getVendorPhoneNumber() {
		return vendorPhoneNumber;
	}
	public void setVendorPhoneNumber(String vendorPhoneNumber) {
		this.vendorPhoneNumber = vendorPhoneNumber;
	}
	
	
	
}
