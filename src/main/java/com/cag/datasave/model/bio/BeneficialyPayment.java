package com.cag.datasave.model.bio;

import java.math.BigDecimal;
import java.util.Date;

import jakarta.persistence.*;

@Entity
@Table(name = "Beneficialy_Payment_2627_PROD",schema = "DEV_EGOV_DATA")
public class BeneficialyPayment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "PFMSUniqCode", length = 100)
    private String pfmsUniqCode;

    @Column(name = "Bank_Account_No", length = 50)
    private String bankAccountNo;

    @Column(name = "IFSC_Code", length = 40)
    private String ifscCode;

    @Column(name = "Gross_Amount", precision = 18, scale = 2)
    private BigDecimal grossAmount;

    @Column(name = "Net_Amount", precision = 18, scale = 2)
    private BigDecimal netAmount;

    @Column(name = "BemsID")
    private Integer bemsId;

    @Column(name = "Remarks", length = 500)
    private String remarks;

    @Column(name = "BankTransactionID", length = 100)
    private String bankTransactionId;

    @Column(name = "ChequeNumber", length = 50)
    private String chequeNumber;

    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "ChequeDate")
    private Date chequeDate;

    @Column(name = "Gross_Amount_I", precision = 18, scale = 2)
    private BigDecimal grossAmountI;

    @Column(name = "Net_Amount_I", precision = 18, scale = 2)
    private BigDecimal netAmountI;

    @Column(name = "Gross_Amount_C", precision = 18, scale = 2)
    private BigDecimal grossAmountC;

    @Column(name = "Net_Amount_C", precision = 18, scale = 2)
    private BigDecimal netAmountC;

    @Column(name = "Update_By", length = 100)
    private String updateBy;

    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "Update_Date")
    private Date updateDate;

    @Column(name = "Del_Mark")
    private Boolean delMark;

    @Column(name = "Taxable_Amount", precision = 18, scale = 2)
    private BigDecimal taxableAmount;

    @Column(name = "Invoice_No", length = 100)
    private String invoiceNo;

    @Column(name = "TotDeductionAmount", precision = 18, scale = 2)
    private BigDecimal totDeductionAmount;

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getPfmsUniqCode() {
		return pfmsUniqCode;
	}

	public void setPfmsUniqCode(String pfmsUniqCode) {
		this.pfmsUniqCode = pfmsUniqCode;
	}

	public String getBankAccountNo() {
		return bankAccountNo;
	}

	public void setBankAccountNo(String bankAccountNo) {
		this.bankAccountNo = bankAccountNo;
	}

	public String getIfscCode() {
		return ifscCode;
	}

	public void setIfscCode(String ifscCode) {
		this.ifscCode = ifscCode;
	}

	public BigDecimal getGrossAmount() {
		return grossAmount;
	}

	public void setGrossAmount(BigDecimal grossAmount) {
		this.grossAmount = grossAmount;
	}

	public BigDecimal getNetAmount() {
		return netAmount;
	}

	public void setNetAmount(BigDecimal netAmount) {
		this.netAmount = netAmount;
	}

	public Integer getBemsId() {
		return bemsId;
	}

	public void setBemsId(Integer bemsId) {
		this.bemsId = bemsId;
	}

	public String getRemarks() {
		return remarks;
	}

	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}

	public String getBankTransactionId() {
		return bankTransactionId;
	}

	public void setBankTransactionId(String bankTransactionId) {
		this.bankTransactionId = bankTransactionId;
	}

	public String getChequeNumber() {
		return chequeNumber;
	}

	public void setChequeNumber(String chequeNumber) {
		this.chequeNumber = chequeNumber;
	}

	public Date getChequeDate() {
		return chequeDate;
	}

	public void setChequeDate(Date chequeDate) {
		this.chequeDate = chequeDate;
	}

	public BigDecimal getGrossAmountI() {
		return grossAmountI;
	}

	public void setGrossAmountI(BigDecimal grossAmountI) {
		this.grossAmountI = grossAmountI;
	}

	public BigDecimal getNetAmountI() {
		return netAmountI;
	}

	public void setNetAmountI(BigDecimal netAmountI) {
		this.netAmountI = netAmountI;
	}

	public BigDecimal getGrossAmountC() {
		return grossAmountC;
	}

	public void setGrossAmountC(BigDecimal grossAmountC) {
		this.grossAmountC = grossAmountC;
	}

	public BigDecimal getNetAmountC() {
		return netAmountC;
	}

	public void setNetAmountC(BigDecimal netAmountC) {
		this.netAmountC = netAmountC;
	}

	public String getUpdateBy() {
		return updateBy;
	}

	public void setUpdateBy(String updateBy) {
		this.updateBy = updateBy;
	}

	public Date getUpdateDate() {
		return updateDate;
	}

	public void setUpdateDate(Date updateDate) {
		this.updateDate = updateDate;
	}

	public Boolean getDelMark() {
		return delMark;
	}

	public void setDelMark(Boolean delMark) {
		this.delMark = delMark;
	}

	public BigDecimal getTaxableAmount() {
		return taxableAmount;
	}

	public void setTaxableAmount(BigDecimal taxableAmount) {
		this.taxableAmount = taxableAmount;
	}

	public String getInvoiceNo() {
		return invoiceNo;
	}

	public void setInvoiceNo(String invoiceNo) {
		this.invoiceNo = invoiceNo;
	}

	public BigDecimal getTotDeductionAmount() {
		return totDeductionAmount;
	}

	public void setTotDeductionAmount(BigDecimal totDeductionAmount) {
		this.totDeductionAmount = totDeductionAmount;
	}

	
    
    
}