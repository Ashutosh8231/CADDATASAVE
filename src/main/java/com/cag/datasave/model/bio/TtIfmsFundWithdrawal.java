package com.cag.datasave.model.bio;

import jakarta.persistence.*;


@Entity
@Table(
    name = "TT_IFMS_FUND_WITHDRAWAL_2627_PROD",
    schema = "DEV_EGOV_DATA"
)
public class TtIfmsFundWithdrawal {

    @Id
    @Column(name = "WFOID", length = 100)
    private String wfoId;

    @Column(name = "FWD_REF_NO", length = 100)
    private String fwdRefNo;

    @Column(name = "FWD_OU_REGN_ID", length = 100)
    private String fwdOuRegnId;

    @Column(name = "FWD_OU_STATE_UNIT", length = 100)
    private String fwdOuStateUnit;

    @Column(name = "FWD_FIN_ID")
    private Long fwdFinId;

    @Column(name = "GRANT_NO", length = 100)
    private String grantNo;

    @Column(name = "MAJORHD_CODE", length = 100)
    private String majorHdCode;

    @Column(name = "SUBMAJORHD_CODE", length = 100)
    private String subMajorHdCode;

    @Column(name = "MINORHD_CODE", length = 100)
    private String minorHdCode;

    @Column(name = "SUBHD_CODE", length = 100)
    private String subHdCode;

    @Column(name = "DETAIL_HEAD", length = 100)
    private String detailHead;

    @Column(name = "CAT_CODE", length = 100)
    private String catCode;

    @Column(name = "OUID", length = 100)
    private String ouId;

    @Column(name = "FWD_FIN_YEAR", length = 100)
    private String fwdFinYear;

    @Column(name = "GROUP_ID", length = 100)
    private String groupId;

    @Column(name = "FWD_FORWARD_TO", length = 100)
    private String fwdForwardTo;

    @Column(name = "FWDD_SNCTN_DATE", length = 100)
    private String fwddSnctnDate;

    @Column(name = "FWDD_SNCTN_LTTR_NO", length = 100)
    private String fwddSnctnLttrNo;

    @Column(name = "FWDD_INITIATED_BY", length = 100)
    private String fwddInitiatedBy;

    @Column(name = "FWDD_INITIATED_ON", length = 100)
    private String fwddInitiatedOn;

    @Column(name = "FWDD_FINALIZED_ON", length = 100)
    private String fwddFinalizedOn;

    @Column(name = "OU_TYPE", length = 100)
    private String ouType;
    
    @Column(name = "ALLOTTED_ID", length = 50)
    private String allottedId;

	public String getWfoId() {
		return wfoId;
	}

	public void setWfoId(String wfoId) {
		this.wfoId = wfoId;
	}

	public String getFwdRefNo() {
		return fwdRefNo;
	}

	public void setFwdRefNo(String fwdRefNo) {
		this.fwdRefNo = fwdRefNo;
	}

	public String getFwdOuRegnId() {
		return fwdOuRegnId;
	}

	public void setFwdOuRegnId(String fwdOuRegnId) {
		this.fwdOuRegnId = fwdOuRegnId;
	}

	public String getFwdOuStateUnit() {
		return fwdOuStateUnit;
	}

	public void setFwdOuStateUnit(String fwdOuStateUnit) {
		this.fwdOuStateUnit = fwdOuStateUnit;
	}

	public Long getFwdFinId() {
		return fwdFinId;
	}

	public void setFwdFinId(Long fwdFinId) {
		this.fwdFinId = fwdFinId;
	}

	public String getGrantNo() {
		return grantNo;
	}

	public void setGrantNo(String grantNo) {
		this.grantNo = grantNo;
	}

	public String getMajorHdCode() {
		return majorHdCode;
	}

	public void setMajorHdCode(String majorHdCode) {
		this.majorHdCode = majorHdCode;
	}

	public String getSubMajorHdCode() {
		return subMajorHdCode;
	}

	public void setSubMajorHdCode(String subMajorHdCode) {
		this.subMajorHdCode = subMajorHdCode;
	}

	public String getMinorHdCode() {
		return minorHdCode;
	}

	public void setMinorHdCode(String minorHdCode) {
		this.minorHdCode = minorHdCode;
	}

	public String getSubHdCode() {
		return subHdCode;
	}

	public void setSubHdCode(String subHdCode) {
		this.subHdCode = subHdCode;
	}

	public String getDetailHead() {
		return detailHead;
	}

	public void setDetailHead(String detailHead) {
		this.detailHead = detailHead;
	}

	public String getCatCode() {
		return catCode;
	}

	public void setCatCode(String catCode) {
		this.catCode = catCode;
	}

	public String getOuId() {
		return ouId;
	}

	public void setOuId(String ouId) {
		this.ouId = ouId;
	}

	public String getFwdFinYear() {
		return fwdFinYear;
	}

	public void setFwdFinYear(String fwdFinYear) {
		this.fwdFinYear = fwdFinYear;
	}

	public String getGroupId() {
		return groupId;
	}

	public void setGroupId(String groupId) {
		this.groupId = groupId;
	}

	public String getFwdForwardTo() {
		return fwdForwardTo;
	}

	public void setFwdForwardTo(String fwdForwardTo) {
		this.fwdForwardTo = fwdForwardTo;
	}

	public String getFwddSnctnDate() {
		return fwddSnctnDate;
	}

	public void setFwddSnctnDate(String fwddSnctnDate) {
		this.fwddSnctnDate = fwddSnctnDate;
	}

	public String getFwddSnctnLttrNo() {
		return fwddSnctnLttrNo;
	}

	public void setFwddSnctnLttrNo(String fwddSnctnLttrNo) {
		this.fwddSnctnLttrNo = fwddSnctnLttrNo;
	}

	public String getFwddInitiatedBy() {
		return fwddInitiatedBy;
	}

	public void setFwddInitiatedBy(String fwddInitiatedBy) {
		this.fwddInitiatedBy = fwddInitiatedBy;
	}

	public String getFwddInitiatedOn() {
		return fwddInitiatedOn;
	}

	public void setFwddInitiatedOn(String fwddInitiatedOn) {
		this.fwddInitiatedOn = fwddInitiatedOn;
	}

	public String getFwddFinalizedOn() {
		return fwddFinalizedOn;
	}

	public void setFwddFinalizedOn(String fwddFinalizedOn) {
		this.fwddFinalizedOn = fwddFinalizedOn;
	}

	public String getOuType() {
		return ouType;
	}

	public void setOuType(String ouType) {
		this.ouType = ouType;
	}

	public String getAllottedId() {
		return allottedId;
	}

	public void setAllottedId(String allottedId) {
		this.allottedId = allottedId;
	}
    
	
    
}