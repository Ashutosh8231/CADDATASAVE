package com.cag.datasave.model.bio;

import java.util.Date;

import jakarta.persistence.*;

@Entity
@Table(name = "TL_IFMS_BUDGET_ESTIMATION_DTL", schema = "DEV_EGOV_DATA")
public class TLIfmsBudgetEstimationDtl {

    @Id
    @Column(name = "BGTD_ID")
    private Long bgtdId;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "WFOID")
    private TTIfmsBudgetEstimation budgetEstimation;

    @Column(name = "BGTD_HEAD_ID")
    private Long headId;

    @Column(name = "BGTD_REMARK")
    private String remark;

    @Column(name = "BGTD_OBJ_CODE")
    private String objCode;

    @Column(name = "BGTD_SUB_OBJ_CODE")
    private String subObjCode;

    @Column(name = "BGTD_SUB_SUBOBJ_CODE")
    private String subSubObjCode;

    @Column(name = "BGTD_BE_PROJ_AMT")
    private String beProjAmt;

    @Column(name = "BGTD_PROV_REM_CURR_YR_RE")
    private String provRemCurrYrRe;

    @Column(name = "BGTD_PLAN")
    private String plan;

    @Column(name = "BGTD_NONPLAN")
    private String nonPlan;

    @Column(name = "BGTD_PROV_REM_CURR_YR_5_MON_RE")
    private String provRemCurrYr5MonRe;

    @Column(name = "BGTD_BUDGET_TYPE")
    private String budgetType;

    @Temporal(TemporalType.DATE)
    @Column(name = "BGTD_SUBMITTED_ON")
    private Date submittedOn;

    @Column(name = "BGTD_REMARK_PROV")
    private String remarkProv;

    @Column(name = "BGTD_RE_AMT_YEAR")
    private String reAmtYear;

    @Column(name = "BGTD_FIELD_OFFICE_ID")
    private String fieldOfficeId;

	public Long getBgtdId() {
		return bgtdId;
	}

	public void setBgtdId(Long bgtdId) {
		this.bgtdId = bgtdId;
	}

	public TTIfmsBudgetEstimation getBudgetEstimation() {
		return budgetEstimation;
	}

	public void setBudgetEstimation(TTIfmsBudgetEstimation budgetEstimation) {
		this.budgetEstimation = budgetEstimation;
	}

	public Long getHeadId() {
		return headId;
	}

	public void setHeadId(Long headId) {
		this.headId = headId;
	}

	public String getRemark() {
		return remark;
	}

	public void setRemark(String remark) {
		this.remark = remark;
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

	public String getSubSubObjCode() {
		return subSubObjCode;
	}

	public void setSubSubObjCode(String subSubObjCode) {
		this.subSubObjCode = subSubObjCode;
	}

	public String getBeProjAmt() {
		return beProjAmt;
	}

	public void setBeProjAmt(String beProjAmt) {
		this.beProjAmt = beProjAmt;
	}

	public String getProvRemCurrYrRe() {
		return provRemCurrYrRe;
	}

	public void setProvRemCurrYrRe(String provRemCurrYrRe) {
		this.provRemCurrYrRe = provRemCurrYrRe;
	}

	public String getPlan() {
		return plan;
	}

	public void setPlan(String plan) {
		this.plan = plan;
	}

	public String getNonPlan() {
		return nonPlan;
	}

	public void setNonPlan(String nonPlan) {
		this.nonPlan = nonPlan;
	}

	public String getProvRemCurrYr5MonRe() {
		return provRemCurrYr5MonRe;
	}

	public void setProvRemCurrYr5MonRe(String provRemCurrYr5MonRe) {
		this.provRemCurrYr5MonRe = provRemCurrYr5MonRe;
	}

	public String getBudgetType() {
		return budgetType;
	}

	public void setBudgetType(String budgetType) {
		this.budgetType = budgetType;
	}

	public Date getSubmittedOn() {
		return submittedOn;
	}

	public void setSubmittedOn(Date submittedOn) {
		this.submittedOn = submittedOn;
	}

	public String getRemarkProv() {
		return remarkProv;
	}

	public void setRemarkProv(String remarkProv) {
		this.remarkProv = remarkProv;
	}

	public String getReAmtYear() {
		return reAmtYear;
	}

	public void setReAmtYear(String reAmtYear) {
		this.reAmtYear = reAmtYear;
	}

	public String getFieldOfficeId() {
		return fieldOfficeId;
	}

	public void setFieldOfficeId(String fieldOfficeId) {
		this.fieldOfficeId = fieldOfficeId;
	}
    
    
}
