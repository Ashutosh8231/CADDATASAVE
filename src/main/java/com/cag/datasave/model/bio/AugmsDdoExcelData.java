package com.cag.datasave.model.bio;

import jakarta.persistence.*;

@Entity
@Table(name = "TM_DDO_EXCEL", schema = "AUGMENT_DATA")
public class AugmsDdoExcelData {

    @Id
    @Column(name = "DDO_CD")
    private String ddoCd;

    @Column(name = "DDO_DESC")
    private String ddoDesc;

    @Column(name = "PDDO_CD")
    private String pddoCd;

    @Column(name = "PAO_CD")
    private String paoCd;

    @Column(name = "MINISTRY_CD")
    private String ministryCd;

    @Column(name = "DDO_TYPE")
    private String ddoType;

    @Column(name = "DDO_DESG")
    private String ddoDesg;

    @Column(name = "DDO_ADRS", length = 1000)
    private String ddoAdrs;

    @Column(name = "DDO_CITY")
    private String ddoCity;

    @Column(name = "DDO_STATE")
    private String ddoState;

    @Column(name = "DDO_PIN")
    private String ddoPin;

    @Column(name = "DDO_PHONE")
    private String ddoPhone;

    @Column(name = "DDO_FAX")
    private String ddoFax;

    @Column(name = "DDO_EMAIL")
    private String ddoEmail;

    @Column(name = "BANK_CODE")
    private String bankCode;

    @Column(name = "BRANCH_CODE")
    private String branchCode;

    @Column(name = "DDO_FLAG")
    private String ddoFlag;

    @Column(name = "ACTIVE")
    private String active;

    @Column(name = "OFFICE_BRANCH_CODE")
    private String officeBranchCode;

    @Column(name = "PARENT_DDO_CODE")
    private String parentDdoCode;

    @Column(name = "PARENT_BRANCH_DDO_CODE")
    private String parentBranchDdoCode;

    @Column(name = "ADMINDDO_EMAIL")
    private String adminDdoEmail;

	public String getDdoCd() {
		return ddoCd;
	}

	public void setDdoCd(String ddoCd) {
		this.ddoCd = ddoCd;
	}

	public String getDdoDesc() {
		return ddoDesc;
	}

	public void setDdoDesc(String ddoDesc) {
		this.ddoDesc = ddoDesc;
	}

	public String getPddoCd() {
		return pddoCd;
	}

	public void setPddoCd(String pddoCd) {
		this.pddoCd = pddoCd;
	}

	public String getPaoCd() {
		return paoCd;
	}

	public void setPaoCd(String paoCd) {
		this.paoCd = paoCd;
	}

	public String getMinistryCd() {
		return ministryCd;
	}

	public void setMinistryCd(String ministryCd) {
		this.ministryCd = ministryCd;
	}

	public String getDdoType() {
		return ddoType;
	}

	public void setDdoType(String ddoType) {
		this.ddoType = ddoType;
	}

	public String getDdoDesg() {
		return ddoDesg;
	}

	public void setDdoDesg(String ddoDesg) {
		this.ddoDesg = ddoDesg;
	}

	public String getDdoAdrs() {
		return ddoAdrs;
	}

	public void setDdoAdrs(String ddoAdrs) {
		this.ddoAdrs = ddoAdrs;
	}

	public String getDdoCity() {
		return ddoCity;
	}

	public void setDdoCity(String ddoCity) {
		this.ddoCity = ddoCity;
	}

	public String getDdoState() {
		return ddoState;
	}

	public void setDdoState(String ddoState) {
		this.ddoState = ddoState;
	}

	public String getDdoPin() {
		return ddoPin;
	}

	public void setDdoPin(String ddoPin) {
		this.ddoPin = ddoPin;
	}

	public String getDdoPhone() {
		return ddoPhone;
	}

	public void setDdoPhone(String ddoPhone) {
		this.ddoPhone = ddoPhone;
	}

	public String getDdoFax() {
		return ddoFax;
	}

	public void setDdoFax(String ddoFax) {
		this.ddoFax = ddoFax;
	}

	public String getDdoEmail() {
		return ddoEmail;
	}

	public void setDdoEmail(String ddoEmail) {
		this.ddoEmail = ddoEmail;
	}

	public String getBankCode() {
		return bankCode;
	}

	public void setBankCode(String bankCode) {
		this.bankCode = bankCode;
	}

	public String getBranchCode() {
		return branchCode;
	}

	public void setBranchCode(String branchCode) {
		this.branchCode = branchCode;
	}

	public String getDdoFlag() {
		return ddoFlag;
	}

	public void setDdoFlag(String ddoFlag) {
		this.ddoFlag = ddoFlag;
	}

	public String getActive() {
		return active;
	}

	public void setActive(String active) {
		this.active = active;
	}

	public String getOfficeBranchCode() {
		return officeBranchCode;
	}

	public void setOfficeBranchCode(String officeBranchCode) {
		this.officeBranchCode = officeBranchCode;
	}

	public String getParentDdoCode() {
		return parentDdoCode;
	}

	public void setParentDdoCode(String parentDdoCode) {
		this.parentDdoCode = parentDdoCode;
	}

	public String getParentBranchDdoCode() {
		return parentBranchDdoCode;
	}

	public void setParentBranchDdoCode(String parentBranchDdoCode) {
		this.parentBranchDdoCode = parentBranchDdoCode;
	}

	public String getAdminDdoEmail() {
		return adminDdoEmail;
	}

	public void setAdminDdoEmail(String adminDdoEmail) {
		this.adminDdoEmail = adminDdoEmail;
	}
    
    
}