package com.cag.datasave.model.bio;

import java.util.Date;

import jakarta.persistence.*;

@Entity
@Table(name = "TT_IFMS_BUDGET_SURRENDER_2627_PROD", schema = "DEV_EGOV_DATA")
public class TtIfmsBudgetSurrender {

    @Id
    @Column(name = "WFOID")
    private String wfoid;

    @Column(name = "BST_SURRENDER_REF_NO")
    private String bstSurrenderRefNo;

    @Column(name = "BST_FIN_ID")
    private Long bstFinId;

    @Column(name = "BST_DETAIL_HEAD")
    private String bstDetailHead;

    @Column(name = "BST_FIELD_OFFICE_ID")
    private String bstFieldOfficeId;

    @Column(name = "BST_BRANCH_OFFICE_ID")
    private String bstBranchOfficeId;

    @Column(name = "BST_GRANT_NO")
    private String bstGrantNo;

    @Column(name = "BST_MAJORHD_CODE")
    private String bstMajorhdCode;

    @Column(name = "BST_SUB_MAJORHD_CODE")
    private String bstSubMajorhdCode;

    @Column(name = "BST_MINOR_CODE")
    private String bstMinorCode;

    @Column(name = "BST_CAT_ID")
    private String bstCatId;

    @Column(name = "BST_GROUP_ID")
    private String bstGroupId;

    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "BST_SUBMITTED_ON")
    private Date bstSubmittedOn;

    @Column(name = "BST_SUB_HEAD_ID")
    private String bstSubHeadId;

    @Column(name = "BST_FORWARD_TO")
    private String bstForwardTo;

    @Column(name = "BST_SANCTION_LETTER")
    private String bstSanctionLetter;

    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "BST_SAN_ORDER_DATE")
    private Date bstSanOrderDate;

    @Column(name = "BST_CNSLD_WFOID")
    private String bstCnsldWfoid;

    @Column(name = "BST_CNSLD_REF")
    private String bstCnsldRef;

    @Column(name = "BST_OUTCOME_ID")
    private String bstOutcomeId;
    
    @Column(name = "ALLOTTED_ID", length = 50)
    private String allottedId;
    
	public String getWfoid() {
		return wfoid;
	}

	public void setWfoid(String wfoid) {
		this.wfoid = wfoid;
	}

	public String getBstSurrenderRefNo() {
		return bstSurrenderRefNo;
	}

	public void setBstSurrenderRefNo(String bstSurrenderRefNo) {
		this.bstSurrenderRefNo = bstSurrenderRefNo;
	}

	public Long getBstFinId() {
		return bstFinId;
	}

	public void setBstFinId(Long bstFinId) {
		this.bstFinId = bstFinId;
	}

	public String getBstDetailHead() {
		return bstDetailHead;
	}

	public void setBstDetailHead(String bstDetailHead) {
		this.bstDetailHead = bstDetailHead;
	}

	public String getBstFieldOfficeId() {
		return bstFieldOfficeId;
	}

	public void setBstFieldOfficeId(String bstFieldOfficeId) {
		this.bstFieldOfficeId = bstFieldOfficeId;
	}

	public String getBstBranchOfficeId() {
		return bstBranchOfficeId;
	}

	public void setBstBranchOfficeId(String bstBranchOfficeId) {
		this.bstBranchOfficeId = bstBranchOfficeId;
	}

	public String getBstGrantNo() {
		return bstGrantNo;
	}

	public void setBstGrantNo(String bstGrantNo) {
		this.bstGrantNo = bstGrantNo;
	}

	public String getBstMajorhdCode() {
		return bstMajorhdCode;
	}

	public void setBstMajorhdCode(String bstMajorhdCode) {
		this.bstMajorhdCode = bstMajorhdCode;
	}

	public String getBstSubMajorhdCode() {
		return bstSubMajorhdCode;
	}

	public void setBstSubMajorhdCode(String bstSubMajorhdCode) {
		this.bstSubMajorhdCode = bstSubMajorhdCode;
	}

	public String getBstMinorCode() {
		return bstMinorCode;
	}

	public void setBstMinorCode(String bstMinorCode) {
		this.bstMinorCode = bstMinorCode;
	}

	public String getBstCatId() {
		return bstCatId;
	}

	public void setBstCatId(String bstCatId) {
		this.bstCatId = bstCatId;
	}

	public String getBstGroupId() {
		return bstGroupId;
	}

	public void setBstGroupId(String bstGroupId) {
		this.bstGroupId = bstGroupId;
	}

	public Date getBstSubmittedOn() {
		return bstSubmittedOn;
	}

	public void setBstSubmittedOn(Date bstSubmittedOn) {
		this.bstSubmittedOn = bstSubmittedOn;
	}

	public String getBstSubHeadId() {
		return bstSubHeadId;
	}

	public void setBstSubHeadId(String bstSubHeadId) {
		this.bstSubHeadId = bstSubHeadId;
	}

	public String getBstForwardTo() {
		return bstForwardTo;
	}

	public void setBstForwardTo(String bstForwardTo) {
		this.bstForwardTo = bstForwardTo;
	}

	public String getBstSanctionLetter() {
		return bstSanctionLetter;
	}

	public void setBstSanctionLetter(String bstSanctionLetter) {
		this.bstSanctionLetter = bstSanctionLetter;
	}

	public Date getBstSanOrderDate() {
		return bstSanOrderDate;
	}

	public void setBstSanOrderDate(Date bstSanOrderDate) {
		this.bstSanOrderDate = bstSanOrderDate;
	}

	public String getBstCnsldWfoid() {
		return bstCnsldWfoid;
	}

	public void setBstCnsldWfoid(String bstCnsldWfoid) {
		this.bstCnsldWfoid = bstCnsldWfoid;
	}

	public String getBstCnsldRef() {
		return bstCnsldRef;
	}

	public void setBstCnsldRef(String bstCnsldRef) {
		this.bstCnsldRef = bstCnsldRef;
	}

	public String getBstOutcomeId() {
		return bstOutcomeId;
	}

	public void setBstOutcomeId(String bstOutcomeId) {
		this.bstOutcomeId = bstOutcomeId;
	}
	
	

	public String getAllottedId() {
		return allottedId;
	}

	public void setAllottedId(String allottedId) {
		this.allottedId = allottedId;
	}

	@Override
	public String toString() {
		return "TtIfmsBudgetSurrender [wfoid=" + wfoid + ", bstSurrenderRefNo=" + bstSurrenderRefNo + ", bstFinId="
				+ bstFinId + ", bstDetailHead=" + bstDetailHead + ", bstFieldOfficeId=" + bstFieldOfficeId
				+ ", bstBranchOfficeId=" + bstBranchOfficeId + ", bstGrantNo=" + bstGrantNo + ", bstMajorhdCode="
				+ bstMajorhdCode + ", bstSubMajorhdCode=" + bstSubMajorhdCode + ", bstMinorCode=" + bstMinorCode
				+ ", bstCatId=" + bstCatId + ", bstGroupId=" + bstGroupId + ", bstSubmittedOn=" + bstSubmittedOn
				+ ", bstSubHeadId=" + bstSubHeadId + ", bstForwardTo=" + bstForwardTo + ", bstSanctionLetter="
				+ bstSanctionLetter + ", bstSanOrderDate=" + bstSanOrderDate + ", bstCnsldWfoid=" + bstCnsldWfoid
				+ ", bstCnsldRef=" + bstCnsldRef + ", bstOutcomeId=" + bstOutcomeId + "]";
	}
    
}