package com.cag.datasave.model.bio;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(
        name = "BEAMS_DDO_LIST_2526",
        schema = "DEV_EGOV_DATA"
)
public class BeamsDdoList {

    @Id
    @Column(name = "DDO_CD", length = 6)
    private String ddoCd;

    @Column(name = "DDO_DESC", length = 175)
    private String ddoDesc;

    @Column(name = "PDDO_CD", length = 6)
    private String pddoCd;

    @Column(name = "PAO_CD", length = 6)
    private String paoCd;

    @Column(name = "MINISTRY_CD", length = 3)
    private String ministryCd;

    @Column(name = "DDO_TYPE", length = 1)
    private String ddoType;

    @Column(name = "DDO_DESG", length = 130)
    private String ddoDesg;

    @Column(name = "DDO_ADRS", length = 200)
    private String ddoAdrs;

    @Column(name = "DDO_CITY", length = 100)
    private String ddoCity;

    @Column(name = "DDO_STATE", length = 100)
    private String ddoState;

    @Column(name = "DDO_PIN", length = 100)
    private String ddoPin;

    @Column(name = "DDO_PHONE", length = 100)
    private String ddoPhone;

    @Column(name = "DDO_FAX", length = 100)
    private String ddoFax;

    @Column(name = "DDO_EMAIL", length = 100)
    private String ddoEmail;

    @Column(name = "BANK_CODE", length = 3)
    private String bankCode;

    @Column(name = "BRANCH_CODE", length = 3)
    private String branchCode;

    @Column(name = "DDO_FLAG", length = 1)
    private String ddoFlag;

    @Column(name = "ACTIVE", length = 10)
    private String active;

    @Column(name = "OFFICE_BRANCH_CODE", length = 3)
    private String officeBranchCode;

    @Column(name = "PARENT_DDO_CODE", length = 6)
    private String parentDdoCode;

    @Column(name = "PARENT_BRANCH_DDO_CODE", length = 6)
    private String parentBranchDdoCode;

    @Column(name = "ADMINDDO_EMAIL", length = 100)
    private String adminddoEmail;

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

	public String getAdminddoEmail() {
		return adminddoEmail;
	}

	public void setAdminddoEmail(String adminddoEmail) {
		this.adminddoEmail = adminddoEmail;
	}

    // Getters and Setters
    
}