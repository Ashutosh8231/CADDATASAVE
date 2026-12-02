package com.cag.datasave.model.bio;

import java.math.BigDecimal;
import java.util.Date;

import jakarta.persistence.*;


@Entity
@Table(name = "TT_IFMS_EXPENDITURE_BILL_DETAILS_2627_011226", schema = "DEV_EGOV_DATA")
public class TtIfmsExpenditureBillDetails {
    @Id
    @Column(name = "WFOID", nullable = false, length = 50)
    private String wfoid;

    @Column(name = "FIN_ID", length = 9)
    private String finId;

    @Column(name = "GRANT_NO", length = 200)
    private String grantNo;

    @Column(name = "MAJORHD_CODE", length = 200)
    private String majorhdCode;

    @Column(name = "SUBMAJORHD_CODE", length = 200)
    private String submajorhdCode;

    @Column(name = "MINORHD_CODE", length = 200)
    private String minorhdCode;

    @Column(name = "SUBHD_CODE", length = 200)
    private String subhdCode;

    @Column(name = "DETAIL_HEAD", length = 200)
    private String detailHead;

    @Column(name = "BUDGET_CATEGORY", length = 200)
    private String budgetCategory;

    @Column(name = "DDO_NAME", length = 200)
    private String ddoName;

    @Column(name = "EMPG_ID", length = 200)
    private String empgId;

    @Column(name = "EXP_APP_NO", length = 200)
    private String expAppNo;

    @Column(name = "EXPENDITURE_TYPE", length = 200)
    private String expenditureType;

    @Column(name = "EXP_CHALLAN_APP_NO", length = 200)
    private String expChallanAppNo;

    @Column(name = "EIS_APP_NO", length = 200)
    private String eisAppNo;

    @Column(name = "FINAL_REMARKS", length = 200)
    private String finalRemarks;

    @Column(name = "OFFICEID", length = 100)
    private String officeId;

    @Temporal(TemporalType.DATE)
    @Column(name = "CREATED_ON")
    private Date createdOn;

    @Column(name = "PARENT_DDO_CODE")
    private BigDecimal parentDdoCode;

    @Column(name = "BST_FORWARD_TO", length = 100)
    private String bstForwardTo;

    @Column(name = "EMP_ID", length = 100)
    private String empId;
    
    @Column(name = "CREATED_ID", length = 100)
    private Integer createdId;
    
	public Integer getCreatedId() {
		return createdId;
	}

	public void setCreatedId(Integer createdId) {
		this.createdId = createdId;
	}

	public String getWfoid() {
		return wfoid;
	}

	public void setWfoid(String wfoid) {
		this.wfoid = wfoid;
	}

	public String getFinId() {
		return finId;
	}

	public void setFinId(String finId) {
		this.finId = finId;
	}

	public String getGrantNo() {
		return grantNo;
	}

	public void setGrantNo(String grantNo) {
		this.grantNo = grantNo;
	}

	public String getMajorhdCode() {
		return majorhdCode;
	}

	public void setMajorhdCode(String majorhdCode) {
		this.majorhdCode = majorhdCode;
	}

	public String getSubmajorhdCode() {
		return submajorhdCode;
	}

	public void setSubmajorhdCode(String submajorhdCode) {
		this.submajorhdCode = submajorhdCode;
	}

	public String getMinorhdCode() {
		return minorhdCode;
	}

	public void setMinorhdCode(String minorhdCode) {
		this.minorhdCode = minorhdCode;
	}

	public String getSubhdCode() {
		return subhdCode;
	}

	public void setSubhdCode(String subhdCode) {
		this.subhdCode = subhdCode;
	}

	public String getDetailHead() {
		return detailHead;
	}

	public void setDetailHead(String detailHead) {
		this.detailHead = detailHead;
	}

	public String getBudgetCategory() {
		return budgetCategory;
	}

	public void setBudgetCategory(String budgetCategory) {
		this.budgetCategory = budgetCategory;
	}

	public String getDdoName() {
		return ddoName;
	}

	public void setDdoName(String ddoName) {
		this.ddoName = ddoName;
	}

	public String getEmpgId() {
		return empgId;
	}

	public void setEmpgId(String empgId) {
		this.empgId = empgId;
	}

	public String getExpAppNo() {
		return expAppNo;
	}

	public void setExpAppNo(String expAppNo) {
		this.expAppNo = expAppNo;
	}

	public String getExpenditureType() {
		return expenditureType;
	}

	public void setExpenditureType(String expenditureType) {
		this.expenditureType = expenditureType;
	}

	public String getExpChallanAppNo() {
		return expChallanAppNo;
	}

	public void setExpChallanAppNo(String expChallanAppNo) {
		this.expChallanAppNo = expChallanAppNo;
	}

	public String getEisAppNo() {
		return eisAppNo;
	}

	public void setEisAppNo(String eisAppNo) {
		this.eisAppNo = eisAppNo;
	}

	public String getFinalRemarks() {
		return finalRemarks;
	}

	public void setFinalRemarks(String finalRemarks) {
		this.finalRemarks = finalRemarks;
	}

	public String getOfficeId() {
		return officeId;
	}

	public void setOfficeId(String officeId) {
		this.officeId = officeId;
	}

	public Date getCreatedOn() {
		return createdOn;
	}

	public void setCreatedOn(Date createdOn) {
		this.createdOn = createdOn;
	}

	public BigDecimal getParentDdoCode() {
		return parentDdoCode;
	}

	public void setParentDdoCode(BigDecimal parentDdoCode) {
		this.parentDdoCode = parentDdoCode;
	}

	public String getBstForwardTo() {
		return bstForwardTo;
	}

	public void setBstForwardTo(String bstForwardTo) {
		this.bstForwardTo = bstForwardTo;
	}

	public String getEmpId() {
		return empId;
	}

	public void setEmpId(String empId) {
		this.empId = empId;
	}

    
}
