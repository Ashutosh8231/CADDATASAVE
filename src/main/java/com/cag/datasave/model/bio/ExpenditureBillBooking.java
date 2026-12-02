package com.cag.datasave.model.bio;


import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.IdClass;
import jakarta.persistence.Table;

@Entity
@Table(name = "TL_IFMS_EXPENDITURE_BILL_BOOKING", schema = "DEV_EGOV_DATA")
public class ExpenditureBillBooking {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)   
    @Column(name = "EMP_ID")
    private Long empId;

    @Column(name = "WFOID", nullable = false, length = 50)
    private String wfoid;

    @Column(name = "VENDOR", length = 200)
    private String vendor;

    @Column(name = "VENDOR_CODE", length = 50)
    private String vendorCode;

    @Column(name = "BANK_ACCOUNT", length = 50)
    private String bankAccount;

    @Column(name = "IFSC_CODE", length = 20)
    private String ifscCode;

    @Column(name = "INVOICE_NO", length = 100)
    private String invoiceNo;

    @Column(name = "GROSS_AMOUNT", length = 50)
    private String grossAmount;

    @Column(name = "DEDUCTION_AMOUNT", length = 50)
    private String deductionAmount;

    @Column(name = "NET_AMOUNT", length = 50)
    private String netAmount;

    @Column(name = "BEAMS_ID", length = 100)
    private String beamsId;

    @Column(name = "CREATEDON")
    private LocalDateTime createdOn;

    @Column(name = "STATUS", length = 30)
    private String status;

	public Long getEmpId() {
		return empId;
	}

	public void setEmpId(Long empId) {
		this.empId = empId;
	}

	public String getWfoid() {
		return wfoid;
	}

	public void setWfoid(String wfoid) {
		this.wfoid = wfoid;
	}

	public String getVendor() {
		return vendor;
	}

	public void setVendor(String vendor) {
		this.vendor = vendor;
	}

	public String getVendorCode() {
		return vendorCode;
	}

	public void setVendorCode(String vendorCode) {
		this.vendorCode = vendorCode;
	}

	public String getBankAccount() {
		return bankAccount;
	}

	public void setBankAccount(String bankAccount) {
		this.bankAccount = bankAccount;
	}

	public String getIfscCode() {
		return ifscCode;
	}

	public void setIfscCode(String ifscCode) {
		this.ifscCode = ifscCode;
	}

	public String getInvoiceNo() {
		return invoiceNo;
	}

	public void setInvoiceNo(String invoiceNo) {
		this.invoiceNo = invoiceNo;
	}

	public String getGrossAmount() {
		return grossAmount;
	}

	public void setGrossAmount(String grossAmount) {
		this.grossAmount = grossAmount;
	}

	public String getDeductionAmount() {
		return deductionAmount;
	}

	public void setDeductionAmount(String deductionAmount) {
		this.deductionAmount = deductionAmount;
	}

	public String getNetAmount() {
		return netAmount;
	}

	public void setNetAmount(String netAmount) {
		this.netAmount = netAmount;
	}

	public String getBeamsId() {
		return beamsId;
	}

	public void setBeamsId(String beamsId) {
		this.beamsId = beamsId;
	}

	public LocalDateTime getCreatedOn() {
		return createdOn;
	}

	public void setCreatedOn(LocalDateTime createdOn) {
		this.createdOn = createdOn;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

    // Generate getters and setters
    
}