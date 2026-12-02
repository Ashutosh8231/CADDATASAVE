package com.cag.datasave.model.bio;

import java.math.BigDecimal;
import java.util.Date;

import jakarta.persistence.*;

@Entity
@Table(name = "Beams_Deductions_2627_PROD",schema = "DEV_EGOV_DATA")
public class BeamsDeductions {

    @Id
    @Column(name = "ID")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "PFMSUniqCode")
    private String pfmsUniqCode;

    @Column(name = "BemsEXPID")
    private Integer bemsEXPID;

    @Column(name = "GrantNo")
    private String grantNo;

    @Column(name = "FunctionHead")
    private String functionHead;

    @Column(name = "Objhead")
    private String objhead;

    @Column(name = "Category")
    private String category;

    @Column(name = "Amount")
    private BigDecimal amount;

    @Column(name = "Ded_Rate")
    private BigDecimal dedRate;

    @Column(name = "StatusPfms")
    private String statusPfms;

    @Column(name = "Amount_I")
    private BigDecimal amountI;

    @Column(name = "Amount_C")
    private BigDecimal amountC;

    @Column(name = "DelMark")
    private Boolean delMark;

    @Column(name = "AmountDedCal")
    private BigDecimal amountDedCal;

    @Column(name = "Remark")
    private String remark;

    @Column(name = "DDOCode")
    private String ddoCode;

    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "Update_Date")
    private Date updateDate;

    @Column(name = "Update_By")
    private String updateBy;

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public String getPfmsUniqCode() {
		return pfmsUniqCode;
	}

	public void setPfmsUniqCode(String pfmsUniqCode) {
		this.pfmsUniqCode = pfmsUniqCode;
	}

	public Integer getBemsEXPID() {
		return bemsEXPID;
	}

	public void setBemsEXPID(Integer bemsEXPID) {
		this.bemsEXPID = bemsEXPID;
	}

	public String getGrantNo() {
		return grantNo;
	}

	public void setGrantNo(String grantNo) {
		this.grantNo = grantNo;
	}

	public String getFunctionHead() {
		return functionHead;
	}

	public void setFunctionHead(String functionHead) {
		this.functionHead = functionHead;
	}

	public String getObjhead() {
		return objhead;
	}

	public void setObjhead(String objhead) {
		this.objhead = objhead;
	}

	public String getCategory() {
		return category;
	}

	public void setCategory(String category) {
		this.category = category;
	}

	public BigDecimal getAmount() {
		return amount;
	}

	public void setAmount(BigDecimal amount) {
		this.amount = amount;
	}

	public BigDecimal getDedRate() {
		return dedRate;
	}

	public void setDedRate(BigDecimal dedRate) {
		this.dedRate = dedRate;
	}

	public String getStatusPfms() {
		return statusPfms;
	}

	public void setStatusPfms(String statusPfms) {
		this.statusPfms = statusPfms;
	}

	public BigDecimal getAmountI() {
		return amountI;
	}

	public void setAmountI(BigDecimal amountI) {
		this.amountI = amountI;
	}

	public BigDecimal getAmountC() {
		return amountC;
	}

	public void setAmountC(BigDecimal amountC) {
		this.amountC = amountC;
	}

	public Boolean getDelMark() {
		return delMark;
	}

	public void setDelMark(Boolean delMark) {
		this.delMark = delMark;
	}

	public BigDecimal getAmountDedCal() {
		return amountDedCal;
	}

	public void setAmountDedCal(BigDecimal amountDedCal) {
		this.amountDedCal = amountDedCal;
	}

	public String getRemark() {
		return remark;
	}

	public void setRemark(String remark) {
		this.remark = remark;
	}

	public String getDdoCode() {
		return ddoCode;
	}

	public void setDdoCode(String ddoCode) {
		this.ddoCode = ddoCode;
	}

	public Date getUpdateDate() {
		return updateDate;
	}

	public void setUpdateDate(Date updateDate) {
		this.updateDate = updateDate;
	}

	public String getUpdateBy() {
		return updateBy;
	}

	public void setUpdateBy(String updateBy) {
		this.updateBy = updateBy;
	}
    
    
    
}