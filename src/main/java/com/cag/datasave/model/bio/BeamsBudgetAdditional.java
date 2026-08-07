package com.cag.datasave.model.bio;

import java.math.BigDecimal;
import java.util.Date;

import jakarta.persistence.*;

@Entity
@Table(name = "BEAMS_BUDGET_ADDTIONAL", schema = "DEV_EGOV_DATA")
public class BeamsBudgetAdditional {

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

    @Column(name = "BUDGET_DDO")
    private BigDecimal budgetDdo;

    @Column(name = "REMARK_DDO")
    private String remarkDdo;

    @Column(name = "BUDGET_HO")
    private BigDecimal budgetHo;

    @Column(name = "REMARK_HO")
    private String remarkHo;

    @Column(name = "AD_BUDGET_I")
    private BigDecimal adBudgetI;

    @Column(name = "REMARK_I")
    private String remarkI;

    @Column(name = "AD_BUDGET_A")
    private BigDecimal adBudgetA;

    @Column(name = "REMARK_A")
    private String remarkA;

    @Column(name = "AD_BUDGET_F")
    private BigDecimal adBudgetF;

    @Column(name = "REMARK_F")
    private String remarkF;

    @Column(name = "FLAG_A")
    private Boolean flagA;

    @Column(name = "FLAG_F")
    private Boolean flagF;

    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "SANCTION_DATE")
    private Date sanctionDate;

    @Column(name = "SANCTION_LATTERNO")
    private String sanctionLatterno;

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

	public Date getSanctionDate() {
		return sanctionDate;
	}

	public void setSanctionDate(Date sanctionDate) {
		this.sanctionDate = sanctionDate;
	}

	public String getSanctionLatterno() {
		return sanctionLatterno;
	}

	public void setSanctionLatterno(String sanctionLatterno) {
		this.sanctionLatterno = sanctionLatterno;
	}

	public String getAllocationType() {
		return allocationType;
	}

	public void setAllocationType(String allocationType) {
		this.allocationType = allocationType;
	}

    // Generate getters and setters
    
    
}