package com.cag.datasave.model.bio;

import java.math.BigDecimal;

import jakarta.persistence.*;

@Entity
@Table(name = "Beams_budget_allocation_2627_PROD", schema = "DEV_EGOV_DATA")
public class BeamsBudgetAllocationMaster {
	
    @Id
    @Column(name = "id")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

	@Column(name = "finyear", length = 10)
	private String finyear;

	@Column(name = "section_code", length = 10)
	private String sectionCode;

	@Column(name = "grant_no", length = 10)
	private String grantNo;

	@Column(name = "majorhd_code", length = 10)
	private String majorhdCode;

	@Column(name = "submajorhd_code", length = 10)
	private String submajorhdCode;

	@Column(name = "minorhd_code", length = 10)
	private String minorhdCode;

	@Column(name = "subhd_code", length = 10)
	private String subhdCode;

	@Column(name = "detailhd_code", length = 10)
	private String detailhdCode;

	@Column(name = "budget_cat", length = 5)
	private String budgetCat;

	@Column(name = "ddo_code", length = 20)
	private String ddoCode;

	@Column(name = "group_id", length = 20)
	private String groupId;

	@Column(name = "budget_type", length = 5)
	private String budgetType;

	@Column(name = "obj_code", length = 10)
	private String objCode;

	@Column(name = "subobj_code", length = 10)
	private String subobjCode;

	@Column(name = "sub_subobj_code", length = 10)
	private String subSubobjCode;

	@Column(name = "allotted_id", length = 20)
	private String allottedId;

    @Column(name = "budget_I")
    private BigDecimal budgetI;

    @Column(name = "remark_I")
    private String remarkI;

    @Column(name = "budget_A")
    private BigDecimal budgetA;

    @Column(name = "remark_A")
    private String remarkA;

    @Column(name = "budget_F")
    private BigDecimal budgetF;

    @Column(name = "remark_F")
    private String remarkF;

    @Column(name = "flag_A")
    private Boolean flagA;

    @Column(name = "flag_F")
    private Boolean flagF;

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

	public String getAllottedId() {
		return allottedId;
	}

	public void setAllottedId(String allottedId) {
		this.allottedId = allottedId;
	}

	public BigDecimal getBudgetI() {
		return budgetI;
	}

	public void setBudgetI(BigDecimal budgetI) {
		this.budgetI = budgetI;
	}

	public String getRemarkI() {
		return remarkI;
	}

	public void setRemarkI(String remarkI) {
		this.remarkI = remarkI;
	}

	public BigDecimal getBudgetA() {
		return budgetA;
	}

	public void setBudgetA(BigDecimal budgetA) {
		this.budgetA = budgetA;
	}

	public String getRemarkA() {
		return remarkA;
	}

	public void setRemarkA(String remarkA) {
		this.remarkA = remarkA;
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

	public Boolean getFlagA() {
		return flagA;
	}

	public void setFlagA(Boolean flagA) {
		this.flagA = flagA;
	}

	public Boolean getFlagF() {
		return flagF;
	}

	public void setFlagF(Boolean flagF) {
		this.flagF = flagF;
	}
    
    
}
