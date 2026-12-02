package com.cag.datasave.model.bio;

import jakarta.persistence.*;

@Entity
@Table(
        name = "TL_IFMS_FUND_REQUEST_DETAIL_2627_PROD",
        schema = "DEV_EGOV_DATA"
)
public class FundRequestDetail {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "AFRD_ID")
    private Long afrdId;

    @Column(name = "WFOID", length = 100)
    private String wfoid;

    @Column(name = "AFRD_OBJ_CODE", length = 50)
    private String afrdObjCode;

    @Column(name = "AFRD_SUB_OBJ_CODE", length = 50)
    private String afrdSubObjCode;

    @Column(name = "AFRD_SUB_SUBOBJ_CODE", length = 50)
    private String afrdSubSubobjCode;

    @Column(name = "AFRD_AMOUNT", length = 50)
    private String afrdAmount;

    @Column(name = "AFRD_REMARK", length = 500)
    private String afrdRemark;

    @Column(name = "AFRD_INIT_AMT", length = 50)
    private String afrdInitAmt;

    @Column(name = "AFRD_ALLOT_AMT", length = 50)
    private String afrdAllotAmt;

    @Column(name = "AFRD_SAO_AMT", length = 50)
    private String afrdSaoAmt;

    @Column(name = "AFRD_ACN_AMT", length = 50)
    private String afrdAcnAmt;


	public String getWfoid() {
		return wfoid;
	}

	public void setWfoid(String wfoid) {
		this.wfoid = wfoid;
	}

	public String getAfrdObjCode() {
		return afrdObjCode;
	}

	public void setAfrdObjCode(String afrdObjCode) {
		this.afrdObjCode = afrdObjCode;
	}

	public String getAfrdSubObjCode() {
		return afrdSubObjCode;
	}

	public void setAfrdSubObjCode(String afrdSubObjCode) {
		this.afrdSubObjCode = afrdSubObjCode;
	}

	public String getAfrdSubSubobjCode() {
		return afrdSubSubobjCode;
	}

	public void setAfrdSubSubobjCode(String afrdSubSubobjCode) {
		this.afrdSubSubobjCode = afrdSubSubobjCode;
	}

	public String getAfrdAmount() {
		return afrdAmount;
	}

	public void setAfrdAmount(String afrdAmount) {
		this.afrdAmount = afrdAmount;
	}

	public String getAfrdRemark() {
		return afrdRemark;
	}

	public void setAfrdRemark(String afrdRemark) {
		this.afrdRemark = afrdRemark;
	}

	public String getAfrdInitAmt() {
		return afrdInitAmt;
	}

	public void setAfrdInitAmt(String afrdInitAmt) {
		this.afrdInitAmt = afrdInitAmt;
	}

	public String getAfrdAllotAmt() {
		return afrdAllotAmt;
	}

	public void setAfrdAllotAmt(String afrdAllotAmt) {
		this.afrdAllotAmt = afrdAllotAmt;
	}

	public String getAfrdSaoAmt() {
		return afrdSaoAmt;
	}

	public void setAfrdSaoAmt(String afrdSaoAmt) {
		this.afrdSaoAmt = afrdSaoAmt;
	}

	public String getAfrdAcnAmt() {
		return afrdAcnAmt;
	}

	public void setAfrdAcnAmt(String afrdAcnAmt) {
		this.afrdAcnAmt = afrdAcnAmt;
	}


    
}