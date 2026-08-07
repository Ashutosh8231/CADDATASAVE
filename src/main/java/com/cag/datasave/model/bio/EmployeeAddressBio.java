package com.cag.datasave.model.bio;


import jakarta.persistence.*;

@Entity
@Table(name = "TL_HRMS_SBOOK_EMP_ADDRESS_MISSING", schema = "DEV_EGOV_DATA")
public class EmployeeAddressBio {

    @Id
    @Column(name = "SEMA_ID")
    private Long id;

    @Column(name = "SEMA_EMPLOYEEID")
    private String employeeId;

    @Column(name = "SEMA_ADDR_TYPE_ID")
    private Integer addressTypeId;

    @Column(name = "SEMA_ADDRESS")
    private String address;

    @Column(name = "SEMA_SCJ_ID")
    private Integer scjId;

    @Column(name = "WFOID")
    private String wfoId;

    @Column(name = "HOUSE_NO")
    private String houseNo;

    @Column(name = "DISTRICT")
    private String district;

    @Column(name = "MOBILENO")
    private String mobileNo;

    @Column(name = "PINCODE")
    private String pincode;

    @Column(name = "SCJ_STAT_ID")
    private String scjStatId;

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getEmployeeId() {
		return employeeId;
	}

	public void setEmployeeId(String employeeId) {
		this.employeeId = employeeId;
	}

	public Integer getAddressTypeId() {
		return addressTypeId;
	}

	public void setAddressTypeId(Integer addressTypeId) {
		this.addressTypeId = addressTypeId;
	}

	public String getAddress() {
		return address;
	}

	public void setAddress(String address) {
		this.address = address;
	}

	public Integer getScjId() {
		return scjId;
	}

	public void setScjId(Integer scjId) {
		this.scjId = scjId;
	}

	public String getWfoId() {
		return wfoId;
	}

	public void setWfoId(String wfoId) {
		this.wfoId = wfoId;
	}

	public String getHouseNo() {
		return houseNo;
	}

	public void setHouseNo(String houseNo) {
		this.houseNo = houseNo;
	}

	public String getDistrict() {
		return district;
	}

	public void setDistrict(String district) {
		this.district = district;
	}

	public String getMobileNo() {
		return mobileNo;
	}

	public void setMobileNo(String mobileNo) {
		this.mobileNo = mobileNo;
	}

	public String getPincode() {
		return pincode;
	}

	public void setPincode(String pincode) {
		this.pincode = pincode;
	}

	public String getScjStatId() {
		return scjStatId;
	}

	public void setScjStatId(String scjStatId) {
		this.scjStatId = scjStatId;
	}
    
    
}