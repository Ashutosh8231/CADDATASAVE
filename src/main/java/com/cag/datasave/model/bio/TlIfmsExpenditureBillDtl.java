package com.cag.datasave.model.bio;

import java.math.BigDecimal;
import java.util.Date;

import jakarta.persistence.*;

@Entity
@Table(name = "TL_IFMS_EXPENDITURE_BILL_DTL_2627_011226", schema = "DEV_EGOV_DATA")
public class TlIfmsExpenditureBillDtl {
	  
        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        @Column(name = "ID")
        private Long id;
	
	    @Column(name = "EXPENDITURE_ID")
	    private Long expenditureId;

	    @Column(name = "WFOID")
	    private String wfoid;

	    @Column(name = "OBJ_CODE")
	    private String objCode;

	    @Column(name = "SUB_OBJ_CODE")
	    private String subObjCode;

	    @Column(name = "SUB_SUBOBJ_CODE")
	    private String subSubobjCode;

	    @Column(name = "BILL_NUMBER")
	    private String billNumber;

	    @Column(name = "BILL_DATE")
	    private String billDate;

	    @Column(name = "BILL_TYPE")
	    private String billType;

	    @Column(name = "SUB")
	    private String sub;

	    @Column(name = "VENDOR_EMPLOYEE")
	    private String vendorEmployee;

	    @Column(name = "EMPG_ID")
	    private String empgId;

	    @Column(name = "BILL_AMOUNT_ESI")
	    private BigDecimal billAmountEsi;

	    @Column(name = "REMARKS")
	    private String remarks;

	    @Column(name = "FIN_ID")
	    private String finId;

	    @Column(name = "GRANT_NO")
	    private String grantNo;

	    @Column(name = "MAJORHD_CODE")
	    private String majorhdCode;

	    @Column(name = "MINORHD_CODE")
	    private String minorhdCode;

	    @Column(name = "SUBHD_CODE")
	    private String subhdCode;

	    @Column(name = "DETAIL_HEAD")
	    private String detailHead;

	    @Column(name = "DDO_NAME")
	    private String ddoName;

	    @Column(name = "BUDGET_CATEGORY")
	    private String budgetCategory;

	    @Column(name = "RECOVERY_AMOUNT")
	    private String recoveryAmount;

	    @Column(name = "TOTAL_AMOUNT")
	    private String totalAmount;

	    @Column(name = "FINAL_REMARKS")
	    private String finalRemarks;

	    @Column(name = "SANCTION_NO")
	    private String sanctionNo;

	    @Column(name = "SANCTION_DATE")
	    private String sanctionDate;

	    @Column(name = "SANCTION_AMOUNT")
	    private String sanctionAmount;

	    @Column(name = "SANCTION_BY")
	    private String sanctionBy;

	    @Column(name = "SANCTION_PAYMENT_MODE")
	    private String sanctionPaymentMode;

	    @Column(name = "SANCTION_TYPE")
	    private String sanctionType;

	    @Column(name = "IFD_NUMBER")
	    private String ifdNumber;

	    @Column(name = "IFD_DATE")
	    private String ifdDate;

	    @Column(name = "BILL_STATUS")
	    private String billStatus;

	    @Column(name = "SUBMAJORHD_CODE")
	    private String submajorhdCode;

	    @Column(name = "IFSC_CODE",length = 50)
	    private String ifscCode;

	    @Column(name = "BANK_NAME")
	    private String bankName;

	    @Column(name = "CHALLAN_INFORMATION")
	    private String challanInformation;

	    @Column(name = "CHALLAN_FOR")
	    private String challanFor;

	    @Column(name = "INSTRUMENT_NO")
	    private String instrumentNo;

	    @Column(name = "INSTRUMENT_FIN_YEAR")
	    private String instrumentFinYear;

	    @Column(name = "EXPENDITURE_TYPE")
	    private String expenditureType;

	    @Column(name = "CHALLAN_DATE")
	    private String challanDate;

	    @Column(name = "CHALLAN_NAME")
	    private String challanName;

	    @Column(name = "CHALLAN_DD_NUMBER")
	    private String challanDdNumber;

	    @Column(name = "BENEFICIARY_OFFICE_NAME")
	    private String beneficiaryOfficeName;

	    @Column(name = "EXPENDITURE_AMOUNT")
	    private String expenditureAmount;

	    @Column(name = "PENALTY_AMOUNT")
	    private String penaltyAmount;

	    @Column(name = "BILL_AMOUNT")
	    private String billAmount;

	    @Column(name = "TOTAL_ESI_RECOVERY_AMOUNT")
	    private String totalEsiRecoveryAmount;

	    @Column(name = "TOTAL_ESI_BILL_AMOUNT")
	    private String totalEsiBillAmount;

	    @Column(name = "VENDOR")
	    private String vendor;

	    @Column(name = "VENDOR_CODE")
	    private String vendorCode;

	    @Column(name = "BANK_ACCOUNT")
	    private String bankAccount;

	    @Column(name = "INVOICE_NO")
	    private String invoiceNo;

	    @Column(name = "NET_AMOUNT")
	    private String netAmount;

	    @Column(name = "OFFICEID")
	    private String officeId;

	    @Column(name = "EXPENSE_TYPE")
	    private String expenseType;

	    @Column(name = "TOT_DEDUCTION_AMOUNT")
	    private String totDeductionAmount;

	    @Column(name = "TOT_NET_AMOUNT")
	    private String totNetAmount;
	    
	    @Column(name = "PARENT_DDO_CODE")
	    private String parentDdoCode;

	    @Column(name = "CREATED_ON")
	    @Temporal(TemporalType.TIMESTAMP)
	    private Date createdOn;

	    @Column(name = "DD_CHEQUE_IFSC")
	    private String ddChequeIfsc;

	    @Column(name = "PFMS_STATUS")
	    private String pfmsStatus;
	    
	    @Column(name = "BEAMS_ID", length = 100)
	    private Integer beamsId;

		public Long getExpenditureId() {
			return expenditureId;
		}

		public void setExpenditureId(Long expenditureId) {
			this.expenditureId = expenditureId;
		}

		public String getWfoid() {
			return wfoid;
		}

		public void setWfoid(String wfoid) {
			this.wfoid = wfoid;
		}

		public String getObjCode() {
			return objCode;
		}

		public void setObjCode(String objCode) {
			this.objCode = objCode;
		}

		public String getSubObjCode() {
			return subObjCode;
		}

		public void setSubObjCode(String subObjCode) {
			this.subObjCode = subObjCode;
		}

		public String getSubSubobjCode() {
			return subSubobjCode;
		}

		public void setSubSubobjCode(String subSubobjCode) {
			this.subSubobjCode = subSubobjCode;
		}

		public String getBillNumber() {
			return billNumber;
		}

		public void setBillNumber(String billNumber) {
			this.billNumber = billNumber;
		}

		public String getBillDate() {
			return billDate;
		}

		public void setBillDate(String billDate) {
			this.billDate = billDate;
		}

		public String getBillType() {
			return billType;
		}

		public void setBillType(String billType) {
			this.billType = billType;
		}

		public String getSub() {
			return sub;
		}

		public void setSub(String sub) {
			this.sub = sub;
		}

		public String getVendorEmployee() {
			return vendorEmployee;
		}

		public void setVendorEmployee(String vendorEmployee) {
			this.vendorEmployee = vendorEmployee;
		}

		public String getEmpgId() {
			return empgId;
		}

		public void setEmpgId(String empgId) {
			this.empgId = empgId;
		}

		public BigDecimal getBillAmountEsi() {
			return billAmountEsi;
		}

		public void setBillAmountEsi(BigDecimal billAmountEsi) {
			this.billAmountEsi = billAmountEsi;
		}

		public String getRemarks() {
			return remarks;
		}

		public void setRemarks(String remarks) {
			this.remarks = remarks;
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

		public String getDdoName() {
			return ddoName;
		}

		public void setDdoName(String ddoName) {
			this.ddoName = ddoName;
		}

		public String getBudgetCategory() {
			return budgetCategory;
		}

		public void setBudgetCategory(String budgetCategory) {
			this.budgetCategory = budgetCategory;
		}

		public String getRecoveryAmount() {
			return recoveryAmount;
		}

		public void setRecoveryAmount(String recoveryAmount) {
			this.recoveryAmount = recoveryAmount;
		}

		public String getTotalAmount() {
			return totalAmount;
		}

		public void setTotalAmount(String totalAmount) {
			this.totalAmount = totalAmount;
		}

		public String getFinalRemarks() {
			return finalRemarks;
		}

		public void setFinalRemarks(String finalRemarks) {
			this.finalRemarks = finalRemarks;
		}

		public String getSanctionNo() {
			return sanctionNo;
		}

		public void setSanctionNo(String sanctionNo) {
			this.sanctionNo = sanctionNo;
		}

		public String getSanctionDate() {
			return sanctionDate;
		}

		public void setSanctionDate(String sanctionDate) {
			this.sanctionDate = sanctionDate;
		}

		public String getSanctionAmount() {
			return sanctionAmount;
		}

		public void setSanctionAmount(String sanctionAmount) {
			this.sanctionAmount = sanctionAmount;
		}

		public String getSanctionBy() {
			return sanctionBy;
		}

		public void setSanctionBy(String sanctionBy) {
			this.sanctionBy = sanctionBy;
		}

		public String getSanctionPaymentMode() {
			return sanctionPaymentMode;
		}

		public void setSanctionPaymentMode(String sanctionPaymentMode) {
			this.sanctionPaymentMode = sanctionPaymentMode;
		}

		public String getSanctionType() {
			return sanctionType;
		}

		public void setSanctionType(String sanctionType) {
			this.sanctionType = sanctionType;
		}

		public String getIfdNumber() {
			return ifdNumber;
		}

		public void setIfdNumber(String ifdNumber) {
			this.ifdNumber = ifdNumber;
		}

		public String getIfdDate() {
			return ifdDate;
		}

		public void setIfdDate(String ifdDate) {
			this.ifdDate = ifdDate;
		}

		public String getBillStatus() {
			return billStatus;
		}

		public void setBillStatus(String billStatus) {
			this.billStatus = billStatus;
		}

		public String getSubmajorhdCode() {
			return submajorhdCode;
		}

		public void setSubmajorhdCode(String submajorhdCode) {
			this.submajorhdCode = submajorhdCode;
		}

		public String getIfscCode() {
			return ifscCode;
		}

		public void setIfscCode(String ifscCode) {
			this.ifscCode = ifscCode;
		}

		public String getBankName() {
			return bankName;
		}

		public void setBankName(String bankName) {
			this.bankName = bankName;
		}

		public String getChallanInformation() {
			return challanInformation;
		}

		public void setChallanInformation(String challanInformation) {
			this.challanInformation = challanInformation;
		}

		public String getChallanFor() {
			return challanFor;
		}

		public void setChallanFor(String challanFor) {
			this.challanFor = challanFor;
		}

		public String getInstrumentNo() {
			return instrumentNo;
		}

		public void setInstrumentNo(String instrumentNo) {
			this.instrumentNo = instrumentNo;
		}

		public String getInstrumentFinYear() {
			return instrumentFinYear;
		}

		public void setInstrumentFinYear(String instrumentFinYear) {
			this.instrumentFinYear = instrumentFinYear;
		}

		public String getExpenditureType() {
			return expenditureType;
		}

		public void setExpenditureType(String expenditureType) {
			this.expenditureType = expenditureType;
		}

		public String getChallanDate() {
			return challanDate;
		}

		public void setChallanDate(String challanDate) {
			this.challanDate = challanDate;
		}

		public String getChallanName() {
			return challanName;
		}

		public void setChallanName(String challanName) {
			this.challanName = challanName;
		}

		public String getChallanDdNumber() {
			return challanDdNumber;
		}

		public void setChallanDdNumber(String challanDdNumber) {
			this.challanDdNumber = challanDdNumber;
		}

		public String getBeneficiaryOfficeName() {
			return beneficiaryOfficeName;
		}

		public void setBeneficiaryOfficeName(String beneficiaryOfficeName) {
			this.beneficiaryOfficeName = beneficiaryOfficeName;
		}

		public String getExpenditureAmount() {
			return expenditureAmount;
		}

		public void setExpenditureAmount(String expenditureAmount) {
			this.expenditureAmount = expenditureAmount;
		}

		public String getPenaltyAmount() {
			return penaltyAmount;
		}

		public void setPenaltyAmount(String penaltyAmount) {
			this.penaltyAmount = penaltyAmount;
		}

		public String getBillAmount() {
			return billAmount;
		}

		public void setBillAmount(String billAmount) {
			this.billAmount = billAmount;
		}

		public String getTotalEsiRecoveryAmount() {
			return totalEsiRecoveryAmount;
		}

		public void setTotalEsiRecoveryAmount(String totalEsiRecoveryAmount) {
			this.totalEsiRecoveryAmount = totalEsiRecoveryAmount;
		}

		public String getTotalEsiBillAmount() {
			return totalEsiBillAmount;
		}

		public void setTotalEsiBillAmount(String totalEsiBillAmount) {
			this.totalEsiBillAmount = totalEsiBillAmount;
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

		public String getInvoiceNo() {
			return invoiceNo;
		}

		public void setInvoiceNo(String invoiceNo) {
			this.invoiceNo = invoiceNo;
		}

		public String getNetAmount() {
			return netAmount;
		}

		public void setNetAmount(String netAmount) {
			this.netAmount = netAmount;
		}

		public String getOfficeId() {
			return officeId;
		}

		public void setOfficeId(String officeId) {
			this.officeId = officeId;
		}

		public String getExpenseType() {
			return expenseType;
		}

		public void setExpenseType(String expenseType) {
			this.expenseType = expenseType;
		}

		public String getTotDeductionAmount() {
			return totDeductionAmount;
		}

		public void setTotDeductionAmount(String totDeductionAmount) {
			this.totDeductionAmount = totDeductionAmount;
		}

		public String getTotNetAmount() {
			return totNetAmount;
		}

		public void setTotNetAmount(String totNetAmount) {
			this.totNetAmount = totNetAmount;
		}

		public String getParentDdoCode() {
			return parentDdoCode;
		}

		public void setParentDdoCode(String parentDdoCode) {
			this.parentDdoCode = parentDdoCode;
		}

		public Date getCreatedOn() {
			return createdOn;
		}

		public void setCreatedOn(Date createdOn) {
			this.createdOn = createdOn;
		}

		public String getDdChequeIfsc() {
			return ddChequeIfsc;
		}

		public void setDdChequeIfsc(String ddChequeIfsc) {
			this.ddChequeIfsc = ddChequeIfsc;
		}

		public String getPfmsStatus() {
			return pfmsStatus;
		}

		public void setPfmsStatus(String pfmsStatus) {
			this.pfmsStatus = pfmsStatus;
		}

		public Long getId() {
			return id;
		}

		public void setId(Long id) {
			this.id = id;
		}

		public Integer getBeamsId() {
			return beamsId;
		}

		public void setBeamsId(Integer beamsId) {
			this.beamsId = beamsId;
		}
	    
		
	    
	    
}
