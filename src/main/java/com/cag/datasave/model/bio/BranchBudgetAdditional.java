package com.cag.datasave.model.bio;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import jakarta.persistence.*;

@Entity
@Table(name = "Branch_budget_additional_2627_PROD", schema = "DEV_EGOV_DATA")
public class BranchBudgetAdditional {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "finyear", length = 9)
    private String finyear;

    @Column(name = "section_code", length = 1)
    private String sectionCode;

    @Column(name = "grant_no", length = 3)
    private String grantNo;

    @Column(name = "majorhd_code", length = 4)
    private String majorhdCode;

    @Column(name = "submajorhd_code", length = 2)
    private String submajorhdCode;

    @Column(name = "minorhd_code", length = 3)
    private String minorhdCode;

    @Column(name = "subhd_code", length = 2)
    private String subhdCode;

    @Column(name = "detailhd_code", length = 2)
    private String detailhdCode;

    @Column(name = "budget_cat", length = 1)
    private String budgetCat;

    @Column(name = "ddo_code", length = 10)
    private String ddoCode;

    @Column(name = "group_id")
    private String groupId;

    @Column(name = "budget_type", length = 2)
    private String budgetType;

    @Column(name = "obj_code", length = 50)
    private String objCode;

    @Column(name = "subobj_code", length = 50)
    private String subobjCode;

    @Column(name = "remark_F", length = 50)
    private String remarkF;

    @Column(name = "budget_F")
    private BigDecimal budgetF;

    @Column(name = "sub_subobj_code", length = 50)
    private String subSubobjCode;

    @Column(name = "budget")
    private BigDecimal budget;

    @Column(name = "remark", length = 50)
    private String remark;

    @Column(name = "allotted_id", length = 50)
    private String allottedId;

    @Column(name = "sanction_latterno", length = 50)
    private String sanctionLatterNo;

    @Column(name = "sanction_date")
    private LocalDateTime sanctionDate;

    @Column(name = "parent_ddo_code")
    private String parentDdoCode;

    @Column(name = "allocation_type")
    private String allocationType;

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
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

	public String getRemarkF() {
		return remarkF;
	}

	public void setRemarkF(String remarkF) {
		this.remarkF = remarkF;
	}

	public BigDecimal getBudgetF() {
		return budgetF;
	}

	public void setBudgetF(BigDecimal budgetF) {
		this.budgetF = budgetF;
	}

	public String getSubSubobjCode() {
		return subSubobjCode;
	}

	public void setSubSubobjCode(String subSubobjCode) {
		this.subSubobjCode = subSubobjCode;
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

	public String getAllottedId() {
		return allottedId;
	}

	public void setAllottedId(String allottedId) {
		this.allottedId = allottedId;
	}

	public String getSanctionLatterNo() {
		return sanctionLatterNo;
	}

	public void setSanctionLatterNo(String sanctionLatterNo) {
		this.sanctionLatterNo = sanctionLatterNo;
	}

	public LocalDateTime getSanctionDate() {
		return sanctionDate;
	}

	public void setSanctionDate(LocalDateTime sanctionDate) {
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