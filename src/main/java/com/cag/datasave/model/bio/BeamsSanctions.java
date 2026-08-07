package com.cag.datasave.model.bio;

import jakarta.persistence.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "Beams_Sanctions_2425",schema="DEV_EGOV_DATA")
public class BeamsSanctions {

    @Id
    @Column(name = "BemsEXPID", nullable = false)
    private Integer bemsEXPID;

    @Column(name = "SanctionNo", length = 50)
    private String sanctionNo;

    @Column(name = "SanctionDate")
    private LocalDateTime sanctionDate;

    @Column(name = "SanctionAmount", precision = 18, scale = 2)
    private BigDecimal sanctionAmount;

    @Column(name = "CreatedBy", length = 50)
    private String createdBy;

    @Column(name = "PaymentMode")
    private Integer paymentMode;

    @Column(name = "SanctionType")
    private Integer sanctionType;

    @Column(name = "IFDNumber", length = 50)
    private String ifdNumber;

    @Column(name = "IFDDate")
    private LocalDateTime ifdDate;

    @Column(name = "BillStatus", length = 1)
    private String billStatus;

    @Column(name = "PFMSUniqCode", length = 50)
    private String pfmsUniqCode;

    @Column(name = "SanctionDDOcode", length = 6, nullable = false)
    private String sanctionDDOCode;

    @Column(name = "FinYear", length = 9, nullable = false)
    private String finYear;

    @Column(name = "BillNo", length = 50)
    private String billNo;

    @Column(name = "BillDate")
    private LocalDateTime billDate;

    @Column(name = "SancUniqueIdentifier", length = 20)
    private String sancUniqueIdentifier;

    @Column(name = "ErrorDesc")
    @Lob
    private String errorDesc;

    @Column(name = "PfmsBillNumber", length = 25)
    private String pfmsBillNumber;

    @Column(name = "PfmsTokenNumber")
    private Integer pfmsTokenNumber;

    @Column(name = "PfmsBillDate")
    private LocalDateTime pfmsBillDate;

    @Column(name = "PFMSTOKEN_DATE")
    private LocalDateTime pfmsTokenDate;

    @Column(name = "PfmsVoucherNumber", length = 20)
    private String pfmsVoucherNumber;

    @Column(name = "PfmsVoucherDate")
    private LocalDateTime pfmsVoucherDate;

    @Column(name = "BankTransactionID", length = 50)
    private String bankTransactionID;

    @Column(name = "ChequeNumber", length = 6)
    private String chequeNumber;

    @Column(name = "ChequeDate")
    private LocalDateTime chequeDate;

    @Column(name = "Gems_bill", length = 1)
    private String gemsBill;

    @Column(name = "SanctionAmount_I", precision = 18, scale = 2)
    private BigDecimal sanctionAmountI;

    @Column(name = "SanctionAmount_C", precision = 18, scale = 2)
    private BigDecimal sanctionAmountC;

    @Column(name = "Update_Date")
    private LocalDateTime updateDate;

    @Column(name = "Update_By", length = 50)
    private String updateBy;

    @Column(name = "VBCategory", length = 1)
    private String vbCategory;

    @Column(name = "IdentifierCounter")
    private Integer identifierCounter;

    @Column(name = "Status", length = 150)
    private String status;

    @Column(name = "StatusDelete")
    private Boolean statusDelete;

    @Column(name = "Bill_Type", length = 1)
    private String billType;

    @Column(name = "NPBDate")
    private LocalDateTime npbDate;

    @Column(name = "Is_GemBill")
    private Boolean isGemBill;

    @Column(name = "GemBill_RefNo", length = 50)
    private String gemBillRefNo;

	public Integer getBemsEXPID() {
		return bemsEXPID;
	}

	public void setBemsEXPID(Integer bemsEXPID) {
		this.bemsEXPID = bemsEXPID;
	}

	public String getSanctionNo() {
		return sanctionNo;
	}

	public void setSanctionNo(String sanctionNo) {
		this.sanctionNo = sanctionNo;
	}

	public LocalDateTime getSanctionDate() {
		return sanctionDate;
	}

	public void setSanctionDate(LocalDateTime sanctionDate) {
		this.sanctionDate = sanctionDate;
	}

	public BigDecimal getSanctionAmount() {
		return sanctionAmount;
	}

	public void setSanctionAmount(BigDecimal sanctionAmount) {
		this.sanctionAmount = sanctionAmount;
	}

	public String getCreatedBy() {
		return createdBy;
	}

	public void setCreatedBy(String createdBy) {
		this.createdBy = createdBy;
	}

	public Integer getPaymentMode() {
		return paymentMode;
	}

	public void setPaymentMode(Integer paymentMode) {
		this.paymentMode = paymentMode;
	}

	public Integer getSanctionType() {
		return sanctionType;
	}

	public void setSanctionType(Integer sanctionType) {
		this.sanctionType = sanctionType;
	}

	public String getIfdNumber() {
		return ifdNumber;
	}

	public void setIfdNumber(String ifdNumber) {
		this.ifdNumber = ifdNumber;
	}

	public LocalDateTime getIfdDate() {
		return ifdDate;
	}

	public void setIfdDate(LocalDateTime ifdDate) {
		this.ifdDate = ifdDate;
	}

	public String getBillStatus() {
		return billStatus;
	}

	public void setBillStatus(String billStatus) {
		this.billStatus = billStatus;
	}

	public String getPfmsUniqCode() {
		return pfmsUniqCode;
	}

	public void setPfmsUniqCode(String pfmsUniqCode) {
		this.pfmsUniqCode = pfmsUniqCode;
	}

	public String getSanctionDDOCode() {
		return sanctionDDOCode;
	}

	public void setSanctionDDOCode(String sanctionDDOCode) {
		this.sanctionDDOCode = sanctionDDOCode;
	}

	public String getFinYear() {
		return finYear;
	}

	public void setFinYear(String finYear) {
		this.finYear = finYear;
	}

	public String getBillNo() {
		return billNo;
	}

	public void setBillNo(String billNo) {
		this.billNo = billNo;
	}

	public LocalDateTime getBillDate() {
		return billDate;
	}

	public void setBillDate(LocalDateTime billDate) {
		this.billDate = billDate;
	}

	public String getSancUniqueIdentifier() {
		return sancUniqueIdentifier;
	}

	public void setSancUniqueIdentifier(String sancUniqueIdentifier) {
		this.sancUniqueIdentifier = sancUniqueIdentifier;
	}

	public String getErrorDesc() {
		return errorDesc;
	}

	public void setErrorDesc(String errorDesc) {
		this.errorDesc = errorDesc;
	}

	public String getPfmsBillNumber() {
		return pfmsBillNumber;
	}

	public void setPfmsBillNumber(String pfmsBillNumber) {
		this.pfmsBillNumber = pfmsBillNumber;
	}

	public Integer getPfmsTokenNumber() {
		return pfmsTokenNumber;
	}

	public void setPfmsTokenNumber(Integer pfmsTokenNumber) {
		this.pfmsTokenNumber = pfmsTokenNumber;
	}

	public LocalDateTime getPfmsBillDate() {
		return pfmsBillDate;
	}

	public void setPfmsBillDate(LocalDateTime pfmsBillDate) {
		this.pfmsBillDate = pfmsBillDate;
	}

	public LocalDateTime getPfmsTokenDate() {
		return pfmsTokenDate;
	}

	public void setPfmsTokenDate(LocalDateTime pfmsTokenDate) {
		this.pfmsTokenDate = pfmsTokenDate;
	}

	public String getPfmsVoucherNumber() {
		return pfmsVoucherNumber;
	}

	public void setPfmsVoucherNumber(String pfmsVoucherNumber) {
		this.pfmsVoucherNumber = pfmsVoucherNumber;
	}

	public LocalDateTime getPfmsVoucherDate() {
		return pfmsVoucherDate;
	}

	public void setPfmsVoucherDate(LocalDateTime pfmsVoucherDate) {
		this.pfmsVoucherDate = pfmsVoucherDate;
	}

	public String getBankTransactionID() {
		return bankTransactionID;
	}

	public void setBankTransactionID(String bankTransactionID) {
		this.bankTransactionID = bankTransactionID;
	}

	public String getChequeNumber() {
		return chequeNumber;
	}

	public void setChequeNumber(String chequeNumber) {
		this.chequeNumber = chequeNumber;
	}

	public LocalDateTime getChequeDate() {
		return chequeDate;
	}

	public void setChequeDate(LocalDateTime chequeDate) {
		this.chequeDate = chequeDate;
	}

	public String getGemsBill() {
		return gemsBill;
	}

	public void setGemsBill(String gemsBill) {
		this.gemsBill = gemsBill;
	}

	public BigDecimal getSanctionAmountI() {
		return sanctionAmountI;
	}

	public void setSanctionAmountI(BigDecimal sanctionAmountI) {
		this.sanctionAmountI = sanctionAmountI;
	}

	public BigDecimal getSanctionAmountC() {
		return sanctionAmountC;
	}

	public void setSanctionAmountC(BigDecimal sanctionAmountC) {
		this.sanctionAmountC = sanctionAmountC;
	}

	public LocalDateTime getUpdateDate() {
		return updateDate;
	}

	public void setUpdateDate(LocalDateTime updateDate) {
		this.updateDate = updateDate;
	}

	public String getUpdateBy() {
		return updateBy;
	}

	public void setUpdateBy(String updateBy) {
		this.updateBy = updateBy;
	}

	public String getVbCategory() {
		return vbCategory;
	}

	public void setVbCategory(String vbCategory) {
		this.vbCategory = vbCategory;
	}

	public Integer getIdentifierCounter() {
		return identifierCounter;
	}

	public void setIdentifierCounter(Integer identifierCounter) {
		this.identifierCounter = identifierCounter;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public Boolean getStatusDelete() {
		return statusDelete;
	}

	public void setStatusDelete(Boolean statusDelete) {
		this.statusDelete = statusDelete;
	}

	public String getBillType() {
		return billType;
	}

	public void setBillType(String billType) {
		this.billType = billType;
	}

	public LocalDateTime getNpbDate() {
		return npbDate;
	}

	public void setNpbDate(LocalDateTime npbDate) {
		this.npbDate = npbDate;
	}

	public Boolean getIsGemBill() {
		return isGemBill;
	}

	public void setIsGemBill(Boolean isGemBill) {
		this.isGemBill = isGemBill;
	}

	public String getGemBillRefNo() {
		return gemBillRefNo;
	}

	public void setGemBillRefNo(String gemBillRefNo) {
		this.gemBillRefNo = gemBillRefNo;
	}
    
    
}