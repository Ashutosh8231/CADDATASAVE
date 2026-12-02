package com.cag.datasave.model.bio;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "TT_IFMS_BUDGET_GRANT_2627_PROD", schema = "DEV_EGOV_DATA")
public class IfmsBudgetGrant {

    @Id
    @Column(name = "WFOID", length = 50)
    private String wfoid;

    @Column(name = "BGTG_GRANT_REF_NO", length = 50)
    private String bgtgGrantRefNo;

    @Column(name = "BGTG_FIN_ID")
    private Long bgtgFinId;

    @Column(name = "BGTG_GRANT_REF_DATE")
    private java.sql.Date bgtgGrantRefDate;

    @Column(name = "BGTG_OU_REGN_ID", length = 20)
    private String bgtgOuRegnId;

    @Column(name = "BGTG_APPROVE_REF_CODE", length = 20)
    private String bgtgApproveRefCode;

    @Column(name = "BGTG_MINORHD_CODE", length = 20)
    private String bgtgMinorhdCode;

    @Column(name = "BGTG_DETAIL_HEAD", length = 20)
    private String bgtgDetailHead;

    @Column(name = "BGTG_GRANT_NO", length = 20)
    private String bgtgGrantNo;

    @Column(name = "BGTG_SUBMAJORHD_CODE", length = 20)
    private String bgtgSubmajorhdCode;

    @Column(name = "BGTG_SUBHD_CODE", length = 20)
    private String bgtgSubhdCode;

    @Column(name = "BGTG_MAJORHD_CODE", length = 20)
    private String bgtgMajorhdCode;

    @Column(name = "BGTG_CAT_CODE", length = 20)
    private String bgtgCatCode;

    @Column(name = "BGTG_DDG_SUB_COUNT")
    private Long bgtgDdgSubCount;

	public String getWfoid() {
		return wfoid;
	}

	public void setWfoid(String wfoid) {
		this.wfoid = wfoid;
	}

	public String getBgtgGrantRefNo() {
		return bgtgGrantRefNo;
	}

	public void setBgtgGrantRefNo(String bgtgGrantRefNo) {
		this.bgtgGrantRefNo = bgtgGrantRefNo;
	}

	public Long getBgtgFinId() {
		return bgtgFinId;
	}

	public void setBgtgFinId(Long bgtgFinId) {
		this.bgtgFinId = bgtgFinId;
	}

	public java.sql.Date getBgtgGrantRefDate() {
		return bgtgGrantRefDate;
	}

	public void setBgtgGrantRefDate(java.sql.Date bgtgGrantRefDate) {
		this.bgtgGrantRefDate = bgtgGrantRefDate;
	}

	public String getBgtgOuRegnId() {
		return bgtgOuRegnId;
	}

	public void setBgtgOuRegnId(String bgtgOuRegnId) {
		this.bgtgOuRegnId = bgtgOuRegnId;
	}

	public String getBgtgApproveRefCode() {
		return bgtgApproveRefCode;
	}

	public void setBgtgApproveRefCode(String bgtgApproveRefCode) {
		this.bgtgApproveRefCode = bgtgApproveRefCode;
	}

	public String getBgtgMinorhdCode() {
		return bgtgMinorhdCode;
	}

	public void setBgtgMinorhdCode(String bgtgMinorhdCode) {
		this.bgtgMinorhdCode = bgtgMinorhdCode;
	}

	public String getBgtgDetailHead() {
		return bgtgDetailHead;
	}

	public void setBgtgDetailHead(String bgtgDetailHead) {
		this.bgtgDetailHead = bgtgDetailHead;
	}

	public String getBgtgGrantNo() {
		return bgtgGrantNo;
	}

	public void setBgtgGrantNo(String bgtgGrantNo) {
		this.bgtgGrantNo = bgtgGrantNo;
	}

	public String getBgtgSubmajorhdCode() {
		return bgtgSubmajorhdCode;
	}

	public void setBgtgSubmajorhdCode(String bgtgSubmajorhdCode) {
		this.bgtgSubmajorhdCode = bgtgSubmajorhdCode;
	}

	public String getBgtgSubhdCode() {
		return bgtgSubhdCode;
	}

	public void setBgtgSubhdCode(String bgtgSubhdCode) {
		this.bgtgSubhdCode = bgtgSubhdCode;
	}

	public String getBgtgMajorhdCode() {
		return bgtgMajorhdCode;
	}

	public void setBgtgMajorhdCode(String bgtgMajorhdCode) {
		this.bgtgMajorhdCode = bgtgMajorhdCode;
	}

	public String getBgtgCatCode() {
		return bgtgCatCode;
	}

	public void setBgtgCatCode(String bgtgCatCode) {
		this.bgtgCatCode = bgtgCatCode;
	}

	public Long getBgtgDdgSubCount() {
		return bgtgDdgSubCount;
	}

	public void setBgtgDdgSubCount(Long bgtgDdgSubCount) {
		this.bgtgDdgSubCount = bgtgDdgSubCount;
	}
    
    
}