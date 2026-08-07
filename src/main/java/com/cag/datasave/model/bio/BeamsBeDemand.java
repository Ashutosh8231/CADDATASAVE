package com.cag.datasave.model.bio;

import java.math.BigDecimal;
import java.util.Date;

import jakarta.annotation.Generated;
import jakarta.persistence.*;

@Entity
@Table(name = "Beams_be_demand", schema = "DEV_EGOV_DATA")
public class BeamsBeDemand {

    @Id
    @Column(name = "id")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
   
    @Column(name = "demand_id")
    private Integer demandId;

    @Column(name = "finyear")
    private String finyear;

    @Column(name = "grant_no")
    private String grantNo;

    @Column(name = "majorhd_code")
    private String majorhdCode;

    @Column(name = "submajorhd_code")
    private String submajorhdCode;

    @Column(name = "minorhd_code")
    private String minorhdCode;

    @Column(name = "subhd_code")
    private String subhdCode;

    @Column(name = "ddo_code")
    private String ddoCode;

    @Column(name = "group_id")
    private String groupId;

    @Column(name = "obj_code")
    private String objCode;

    @Column(name = "subobj_code")
    private String subobjCode;

    @Column(name = "sub_subobj_code")
    private String subSubobjCode;

    @Column(name = "Exp_Yr3")
    private BigDecimal expYr3;

    @Column(name = "Exp_Yr2")
    private BigDecimal expYr2;

    @Column(name = "Exp_Yr1")
    private BigDecimal expYr1;

    @Column(name = "BE_CurrentYr")
    private BigDecimal beCurrentYr;

    @Column(name = "Exp_PrevYr_7month")
    private BigDecimal expPrevYr7month;

    @Column(name = "Exp_CurrentYr_5month")
    private BigDecimal expCurrentYr5month;

    @Column(name = "Exp_CurrentYr_RemainMonth")
    private BigDecimal expCurrentYrRemainMonth;

    @Column(name = "flag_A")
    private Boolean flagA;

    @Column(name = "flag_F")
    private Boolean flagF;

    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "final_date")
    private Date finalDate;

    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "update_date")
    private Date updateDate;

    @Column(name = "update_by")
    private String updateBy;

    @Column(name = "Ac_head")
    private String acHead;

    @Column(name = "budget_cat")
    private String budgetCat;

    @Column(name = "re_ddo")
    private BigDecimal reDdo;

    @Column(name = "be_nextyr_ddo")
    private BigDecimal beNextyrDdo;
    
    

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public Integer getDemandId() {
		return demandId;
	}

	public void setDemandId(Integer demandId) {
		this.demandId = demandId;
	}

	public String getFinyear() {
		return finyear;
	}

	public void setFinyear(String finyear) {
		this.finyear = finyear;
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

	public BigDecimal getExpYr3() {
		return expYr3;
	}

	public void setExpYr3(BigDecimal expYr3) {
		this.expYr3 = expYr3;
	}

	public BigDecimal getExpYr2() {
		return expYr2;
	}

	public void setExpYr2(BigDecimal expYr2) {
		this.expYr2 = expYr2;
	}

	public BigDecimal getExpYr1() {
		return expYr1;
	}

	public void setExpYr1(BigDecimal expYr1) {
		this.expYr1 = expYr1;
	}

	public BigDecimal getBeCurrentYr() {
		return beCurrentYr;
	}

	public void setBeCurrentYr(BigDecimal beCurrentYr) {
		this.beCurrentYr = beCurrentYr;
	}

	public BigDecimal getExpPrevYr7month() {
		return expPrevYr7month;
	}

	public void setExpPrevYr7month(BigDecimal expPrevYr7month) {
		this.expPrevYr7month = expPrevYr7month;
	}

	public BigDecimal getExpCurrentYr5month() {
		return expCurrentYr5month;
	}

	public void setExpCurrentYr5month(BigDecimal expCurrentYr5month) {
		this.expCurrentYr5month = expCurrentYr5month;
	}

	public BigDecimal getExpCurrentYrRemainMonth() {
		return expCurrentYrRemainMonth;
	}

	public void setExpCurrentYrRemainMonth(BigDecimal expCurrentYrRemainMonth) {
		this.expCurrentYrRemainMonth = expCurrentYrRemainMonth;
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

	public Date getFinalDate() {
		return finalDate;
	}

	public void setFinalDate(Date finalDate) {
		this.finalDate = finalDate;
	}

	public Date getUpdateDate() {
		return updateDate;
	}

	public void setUpdateDate(Date updateDate) {
		this.updateDate = updateDate;
	}

	public String getUpdateBy() {
		return updateBy;
	}

	public void setUpdateBy(String updateBy) {
		this.updateBy = updateBy;
	}

	public String getAcHead() {
		return acHead;
	}

	public void setAcHead(String acHead) {
		this.acHead = acHead;
	}

	public String getBudgetCat() {
		return budgetCat;
	}

	public void setBudgetCat(String budgetCat) {
		this.budgetCat = budgetCat;
	}

	public BigDecimal getReDdo() {
		return reDdo;
	}

	public void setReDdo(BigDecimal reDdo) {
		this.reDdo = reDdo;
	}

	public BigDecimal getBeNextyrDdo() {
		return beNextyrDdo;
	}

	public void setBeNextyrDdo(BigDecimal beNextyrDdo) {
		this.beNextyrDdo = beNextyrDdo;
	}
    
    
}
