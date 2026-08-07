package com.cag.datasave.model.bio;

import java.math.BigDecimal;
import java.util.Date;

import jakarta.persistence.*;

@Entity
@Table(name = "BRANCH_BUDGET_ADDITIONAL", schema = "DEV_EGOV_DATA")
public class BranchBudgetAdditional {

    @Id
    @Column(name = "ALLOTTED_ID")
    private String allottedId;

    @Column(name = "FINYEAR")
    private String finyear;

    @Column(name = "SECTION_CODE")
    private String sectionCode;

    @Column(name = "GRANT_NO")
    private String grantNo;

    @Column(name = "MAJORHD_CODE")
    private String majorhdCode;

    @Column(name = "SUBMAJORHD_CODE")
    private String submajorhdCode;

    @Column(name = "MINORHD_CODE")
    private String minorhdCode;

    @Column(name = "SUBHD_CODE")
    private String subhdCode;

    @Column(name = "DETAILHD_CODE")
    private String detailhdCode;

    @Column(name = "BUDGET_CAT")
    private String budgetCat;

    @Column(name = "DDO_CODE")
    private String ddoCode;

    @Column(name = "GROUP_ID")
    private String groupId;

    @Column(name = "BUDGET_TYPE")
    private String budgetType;

    @Column(name = "OBJ_CODE")
    private String objCode;

    @Column(name = "SUBOBJ_CODE")
    private String subobjCode;

    @Column(name = "SUB_SUBOBJ_CODE")
    private String subSubobjCode;

    @Column(name = "BUDGET_F")
    private BigDecimal budgetF;

    @Column(name = "REMARK_F")
    private String remarkF;

    @Column(name = "BUDGET")
    private BigDecimal budget;

    @Column(name = "REMARK")
    private String remark;

    @Column(name = "SANCTION_LATTERNO")
    private String sanctionLatterno;

    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "SANCTION_DATE")
    private Date sanctionDate;

    @Column(name = "PARENT_DDO_CODE")
    private String parentDdoCode;

    @Column(name = "ALLOCATION_TYPE")
    private String allocationType;

	public String getAllottedId() {
		return allottedId;
	}

	public void setAllottedId(String allottedId) {
		this.allottedId = allottedId;
	}

	public String getFinyear() {
		return finyear;
	}

	public void setFinyear(String finyear) {
		this.finyear = finyear;
	}

	public String getSectionCode() {
		return sectionCode;
	}

	public void setSectionCode(String sectionCode) {
		this.sectionCode = sectionCode;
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

	public String getSubmajorhdCode() {
		return submajorhdCode;
	}

	public void setSubmajorhdCode(String submajorhdCode) {
		this.submajorhdCode = submajorhdCode;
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

	public String getDetailhdCode() {
		return detailhdCode;
	}

	public void setDetailhdCode(String detailhdCode) {
		this.detailhdCode = detailhdCode;
	}

	public String getBudgetCat() {
		return budgetCat;
	}

	public void setBudgetCat(String budgetCat) {
		this.budgetCat = budgetCat;
	}

	public String getDdoCode() {
		return ddoCode;
	}

	public void setDdoCode(String ddoCode) {
		this.ddoCode = ddoCode;
	}

	public String getGroupId() {
		return groupId;
	}

	public void setGroupId(String groupId) {
		this.groupId = groupId;
	}

	public String getBudgetType() {
		return budgetType;
	}

	public void setBudgetType(String budgetType) {
		this.budgetType = budgetType;
	}

	public String getObjCode() {
		return objCode;
	}

	public void setObjCode(String objCode) {
		this.objCode = objCode;
	}

	public String getSubobjCode() {
		return subobjCode;
	}

	public void setSubobjCode(String subobjCode) {
		this.subobjCode = subobjCode;
	}

	public String getSubSubobjCode() {
		return subSubobjCode;
	}

	public void setSubSubobjCode(String subSubobjCode) {
		this.subSubobjCode = subSubobjCode;
	}

	public BigDecimal getBudgetF() {
		return budgetF;
	}

	public void setBudgetF(BigDecimal budgetF) {
		this.budgetF = budgetF;
	}

	public String getRemarkF() {
		return remarkF;
	}

	public void setRemarkF(String remarkF) {
		this.remarkF = remarkF;
	}

	public BigDecimal getBudget() {
		return budget;
	}

	public void setBudget(BigDecimal budget) {
		this.budget = budget;
	}

	public String getRemark() {
		return remark;
	}

	public void setRemark(String remark) {
		this.remark = remark;
	}

	public String getSanctionLatterno() {
		return sanctionLatterno;
	}

	public void setSanctionLatterno(String sanctionLatterno) {
		this.sanctionLatterno = sanctionLatterno;
	}

	public Date getSanctionDate() {
		return sanctionDate;
	}

	public void setSanctionDate(Date sanctionDate) {
		this.sanctionDate = sanctionDate;
	}

	public String getParentDdoCode() {
		return parentDdoCode;
	}

	public void setParentDdoCode(String parentDdoCode) {
		this.parentDdoCode = parentDdoCode;
	}

	public String getAllocationType() {
		return allocationType;
	}

	public void setAllocationType(String allocationType) {
		this.allocationType = allocationType;
	}

    
}