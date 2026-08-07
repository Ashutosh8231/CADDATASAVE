package com.cag.datasave.model.bio;

import java.math.BigDecimal;
import java.util.Date;

import jakarta.persistence.*;

@Entity
@Table(name = "pfmsEISdata_2425", schema = "DEV_EGOV_DATA")
public class PfmsEisData {

    @Id
    @Column(name = "ID")
    private Integer id;

    @Column(name = "FinancialYear", length = 9, nullable = false)
    private String financialYear;

    @Column(name = "DDOCODE", length = 6, nullable = false)
    private String ddoCode;

    @Column(name = "SanctionNumber", length = 100, nullable = false)
    private String sanctionNumber;

    @Temporal(TemporalType.DATE)
    @Column(name = "SanctionDate")
    private Date sanctionDate;

    @Column(name = "SanctionAmount", precision = 19, scale = 4)
    private BigDecimal sanctionAmount;

    @Column(name = "BillNumber", length = 100, nullable = false)
    private String billNumber;

    @Temporal(TemporalType.DATE)
    @Column(name = "BillDate")
    private Date billDate;

    @Column(name = "VoucherNumber", length = 15)
    private String voucherNumber;

    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "VoucherDate")
    private Date voucherDate;

    @Column(name = "ExtBillNumber", length = 25)
    private String extBillNumber;

    @Column(name = "GrantNo", length = 5)
    private String grantNo;

    @Column(name = "FuncHeadNo", length = 16, nullable = false)
    private String funcHeadNo;

    @Column(name = "ObjectCode", length = 5, nullable = false)
    private String objectCode;

    @Column(name = "CategoryCode", length = 5)
    private String categoryCode;

    @Column(name = "AccounitngHeadAmount", precision = 19, scale = 4)
    private BigDecimal accountingHeadAmount;

    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "LoadDate")
    private Date loadDate;

    @Column(name = "Ibems_integrated")
    private Boolean ibemsIntegrated;

    @Column(name = "IbemsId")
    private Integer ibemsId;

    @Column(name = "updatd_by", length = 50)
    private String updatedBy;

    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "createDate")
    private Date createDate;

    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "updated_date")
    private Date updatedDate;

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public String getFinancialYear() {
		return financialYear;
	}

	public void setFinancialYear(String financialYear) {
		this.financialYear = financialYear;
	}

	public String getDdoCode() {
		return ddoCode;
	}

	public void setDdoCode(String ddoCode) {
		this.ddoCode = ddoCode;
	}

	public String getSanctionNumber() {
		return sanctionNumber;
	}

	public void setSanctionNumber(String sanctionNumber) {
		this.sanctionNumber = sanctionNumber;
	}

	public Date getSanctionDate() {
		return sanctionDate;
	}

	public void setSanctionDate(Date sanctionDate) {
		this.sanctionDate = sanctionDate;
	}

	public BigDecimal getSanctionAmount() {
		return sanctionAmount;
	}

	public void setSanctionAmount(BigDecimal sanctionAmount) {
		this.sanctionAmount = sanctionAmount;
	}

	public String getBillNumber() {
		return billNumber;
	}

	public void setBillNumber(String billNumber) {
		this.billNumber = billNumber;
	}

	public Date getBillDate() {
		return billDate;
	}

	public void setBillDate(Date billDate) {
		this.billDate = billDate;
	}

	public String getVoucherNumber() {
		return voucherNumber;
	}

	public void setVoucherNumber(String voucherNumber) {
		this.voucherNumber = voucherNumber;
	}

	public Date getVoucherDate() {
		return voucherDate;
	}

	public void setVoucherDate(Date voucherDate) {
		this.voucherDate = voucherDate;
	}

	public String getExtBillNumber() {
		return extBillNumber;
	}

	public void setExtBillNumber(String extBillNumber) {
		this.extBillNumber = extBillNumber;
	}

	public String getGrantNo() {
		return grantNo;
	}

	public void setGrantNo(String grantNo) {
		this.grantNo = grantNo;
	}

	public String getFuncHeadNo() {
		return funcHeadNo;
	}

	public void setFuncHeadNo(String funcHeadNo) {
		this.funcHeadNo = funcHeadNo;
	}

	public String getObjectCode() {
		return objectCode;
	}

	public void setObjectCode(String objectCode) {
		this.objectCode = objectCode;
	}

	public String getCategoryCode() {
		return categoryCode;
	}

	public void setCategoryCode(String categoryCode) {
		this.categoryCode = categoryCode;
	}

	public BigDecimal getAccountingHeadAmount() {
		return accountingHeadAmount;
	}

	public void setAccountingHeadAmount(BigDecimal accountingHeadAmount) {
		this.accountingHeadAmount = accountingHeadAmount;
	}

	public Date getLoadDate() {
		return loadDate;
	}

	public void setLoadDate(Date loadDate) {
		this.loadDate = loadDate;
	}

	public Boolean getIbemsIntegrated() {
		return ibemsIntegrated;
	}

	public void setIbemsIntegrated(Boolean ibemsIntegrated) {
		this.ibemsIntegrated = ibemsIntegrated;
	}

	public Integer getIbemsId() {
		return ibemsId;
	}

	public void setIbemsId(Integer ibemsId) {
		this.ibemsId = ibemsId;
	}

	public String getUpdatedBy() {
		return updatedBy;
	}

	public void setUpdatedBy(String updatedBy) {
		this.updatedBy = updatedBy;
	}

	public Date getCreateDate() {
		return createDate;
	}

	public void setCreateDate(Date createDate) {
		this.createDate = createDate;
	}

	public Date getUpdatedDate() {
		return updatedDate;
	}

	public void setUpdatedDate(Date updatedDate) {
		this.updatedDate = updatedDate;
	}
    
    
}
