package com.cag.datasave.model.bio;

import java.util.Date;

import jakarta.persistence.*;


@Entity
@Table(name = "TT_IFMS_BUDGET_ESTIMATION", schema = "DEV_EGOV_DATA")
public class TTIfmsBudgetEstimation  {

    @Id
    @Column(name = "WFOID")
    private String wfoid;

    @Column(name = "BGT_ESTIMATION_REF_NO")
    private String estimationRefNo;

    @Column(name = "BGT_FIN_ID")
    private Long finId;

    @Column(name = "BGT_ESTIMATION_TYPE")
    private String estimationType;

    @Column(name = "BGT_APPROVE_REF_CODE")
    private String approveRefCode;

    @Column(name = "BGT_DETAIL_HEAD")
    private String detailHead;

    @Column(name = "BGT_FIELD_OFFICE_ID")
    private String fieldOfficeId;

    @Column(name = "BGT_BRANCH_OFFICE_ID")
    private String branchOfficeId;

    @Column(name = "BGT_GRANT_NO")
    private String grantNo;

    @Column(name = "BGT_MAJORHD_CODE")
    private String majorHeadCode;

    @Column(name = "BGT_SUB_MAJORHD_CODE")
    private String subMajorHeadCode;

    @Column(name = "BGT_MINOR_CODE")
    private String minorCode;

    @Column(name = "BGT_CAT_ID")
    private String catId;

    @Column(name = "BGT_GROUP_ID")
    private String groupId;

    @Temporal(TemporalType.DATE)
    @Column(name = "BGT_SUBMITTED_ON")
    private Date submittedOn;

    @Column(name = "BGT_SUB_HEAD_ID")
    private String subHeadId;

    @Column(name = "BGT_OU_REGN_ID")
    private String ouRegnId;

    @Column(name = "BGT_OU_STATE_UNIT")
    private String ouStateUnit;

    @Column(name = "BGTD_PLAN")
    private String plan;

    @Column(name = "APPROVER_ID")
    private String approverId;

    @Column(name = "BGT_EST_CONS_REF_NO")
    private String consolidatedRefNo;

	public String getWfoid() {
		return wfoid;
	}

	public void setWfoid(String wfoid) {
		this.wfoid = wfoid;
	}

	public String getEstimationRefNo() {
		return estimationRefNo;
	}

	public void setEstimationRefNo(String estimationRefNo) {
		this.estimationRefNo = estimationRefNo;
	}

	public Long getFinId() {
		return finId;
	}

	public void setFinId(Long finId) {
		this.finId = finId;
	}

	public String getEstimationType() {
		return estimationType;
	}

	public void setEstimationType(String estimationType) {
		this.estimationType = estimationType;
	}

	public String getApproveRefCode() {
		return approveRefCode;
	}

	public void setApproveRefCode(String approveRefCode) {
		this.approveRefCode = approveRefCode;
	}

	public String getDetailHead() {
		return detailHead;
	}

	public void setDetailHead(String detailHead) {
		this.detailHead = detailHead;
	}

	public String getFieldOfficeId() {
		return fieldOfficeId;
	}

	public void setFieldOfficeId(String fieldOfficeId) {
		this.fieldOfficeId = fieldOfficeId;
	}

	public String getBranchOfficeId() {
		return branchOfficeId;
	}

	public void setBranchOfficeId(String branchOfficeId) {
		this.branchOfficeId = branchOfficeId;
	}

	public String getGrantNo() {
		return grantNo;
	}

	public void setGrantNo(String grantNo) {
		this.grantNo = grantNo;
	}

	public String getMajorHeadCode() {
		return majorHeadCode;
	}

	public void setMajorHeadCode(String majorHeadCode) {
		this.majorHeadCode = majorHeadCode;
	}

	public String getSubMajorHeadCode() {
		return subMajorHeadCode;
	}

	public void setSubMajorHeadCode(String subMajorHeadCode) {
		this.subMajorHeadCode = subMajorHeadCode;
	}

	public String getMinorCode() {
		return minorCode;
	}

	public void setMinorCode(String minorCode) {
		this.minorCode = minorCode;
	}

	public String getCatId() {
		return catId;
	}

	public void setCatId(String catId) {
		this.catId = catId;
	}

	public String getGroupId() {
		return groupId;
	}

	public void setGroupId(String groupId) {
		this.groupId = groupId;
	}

	public Date getSubmittedOn() {
		return submittedOn;
	}

	public void setSubmittedOn(Date submittedOn) {
		this.submittedOn = submittedOn;
	}

	public String getSubHeadId() {
		return subHeadId;
	}

	public void setSubHeadId(String subHeadId) {
		this.subHeadId = subHeadId;
	}

	public String getOuRegnId() {
		return ouRegnId;
	}

	public void setOuRegnId(String ouRegnId) {
		this.ouRegnId = ouRegnId;
	}

	public String getOuStateUnit() {
		return ouStateUnit;
	}

	public void setOuStateUnit(String ouStateUnit) {
		this.ouStateUnit = ouStateUnit;
	}

	public String getPlan() {
		return plan;
	}

	public void setPlan(String plan) {
		this.plan = plan;
	}

	public String getApproverId() {
		return approverId;
	}

	public void setApproverId(String approverId) {
		this.approverId = approverId;
	}

	public String getConsolidatedRefNo() {
		return consolidatedRefNo;
	}

	public void setConsolidatedRefNo(String consolidatedRefNo) {
		this.consolidatedRefNo = consolidatedRefNo;
	}
    
    
}