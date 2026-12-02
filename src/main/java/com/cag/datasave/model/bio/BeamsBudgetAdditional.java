package com.cag.datasave.model.bio;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Date;

import jakarta.persistence.*;

@Entity
@Table(name = "BEAMS_BUDGET_ADDTIONAL_2627_PROD", schema = "DEV_EGOV_DATA")
public class BeamsBudgetAdditional {

	
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID")
    private Long id;
    
    @Column(name = "allotted_id", length = 50)
    private String allottedId;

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

    @Column(name = "ddo_code", length = 6)
    private String ddoCode;
    
    @Column(name = "group_id", length = 1)
    private String groupId;

    @Column(name = "budget_type", length = 2)
    private String budgetType;

    @Column(name = "obj_code", length = 4)
    private String objCode;

    @Column(name = "subobj_code", length = 4)
    private String subobjCode;

    @Column(name = "sub_subobj_code", length = 6)
    private String subSubobjCode;

    @Column(name = "budget_ddo")
    private BigDecimal budgetDdo;

    @Column(name = "remark_ddo", length = 500)
    private String remarkDdo;

    @Column(name = "budget_ho")
    private BigDecimal budgetHo;

    @Column(name = "remark_ho", length = 500)
    private String remarkHo;

    @Column(name = "ad_budget_I")
    private BigDecimal adBudgetI;

    @Column(name = "remark_I", length = 500)
    private String remarkI;
    
    @Column(name = "ad_budget_A")
    private BigDecimal adBudgetA;

    @Column(name = "remark_A", length = 500)
    private String remarkA;

    @Column(name = "ad_budget_F")
    private BigDecimal adBudgetF;

    @Column(name = "remark_F", length = 500)
    private String remarkF;

    @Column(name = "flag_A")
    private Boolean flagA;

    @Column(name = "flag_F")
    private Boolean flagF;

    @Column(name = "sanction_latterno", length = 250)
    private String sanctionLatterNo;

    @Column(name = "sanction_date")
    private LocalDateTime sanctionDate;

    @Column(name = "allocation_type", length = 1)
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

	public BigDecimal getBudgetDdo() {
		return budgetDdo;
	}

	public void setBudgetDdo(BigDecimal budgetDdo) {
		this.budgetDdo = budgetDdo;
	}

	public String getRemarkDdo() {
		return remarkDdo;
	}

	public void setRemarkDdo(String remarkDdo) {
		this.remarkDdo = remarkDdo;
	}

	public BigDecimal getBudgetHo() {
		return budgetHo;
	}

	public void setBudgetHo(BigDecimal budgetHo) {
		this.budgetHo = budgetHo;
	}

	public String getRemarkHo() {
		return remarkHo;
	}

	public void setRemarkHo(String remarkHo) {
		this.remarkHo = remarkHo;
	}

	public BigDecimal getAdBudgetI() {
		return adBudgetI;
	}

	public void setAdBudgetI(BigDecimal adBudgetI) {
		this.adBudgetI = adBudgetI;
	}

	public String getRemarkI() {
		return remarkI;
	}

	public void setRemarkI(String remarkI) {
		this.remarkI = remarkI;
	}

	public BigDecimal getAdBudgetA() {
		return adBudgetA;
	}

	public void setAdBudgetA(BigDecimal adBudgetA) {
		this.adBudgetA = adBudgetA;
	}

	public String getRemarkA() {
		return remarkA;
	}

	public void setRemarkA(String remarkA) {
		this.remarkA = remarkA;
	}

	public BigDecimal getAdBudgetF() {
		return adBudgetF;
	}

	public void setAdBudgetF(BigDecimal adBudgetF) {
		this.adBudgetF = adBudgetF;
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

	public String getAllocationType() {
		return allocationType;
	}

	public void setAllocationType(String allocationType) {
		this.allocationType = allocationType;
	}
    
    
}