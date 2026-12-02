package com.cag.datasave.model.bio;

import jakarta.persistence.*;

@Entity
@Table(name = "TL_IFMS_ALLOCATION_DETAIL_2627_PROD", schema = "DEV_EGOV_DATA")
public class IFMSAllocationDetail {
    @Id
    @Column(name = "ALLD_ID")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long alldId;

    @Column(name = "WFOID")
    private String wfoId;

    @Column(name = "ALLD_HEAD_ID")
    private Long alldHeadId;

    @Column(name = "ALLD_PLAN")
    private Double alldPlan;

    @Column(name = "ALLD_NONPLAN")
    private Double alldNonPlan;

    @Column(name = "ALLD_REMARK")
    private String alldRemark;

    @Column(name = "ALLD_HEAD_CHECK")
    private String alldHeadCheck;

    @Column(name = "ALLD_NER_REVENUE")
    private Double alldNerRevenue;

    @Column(name = "ALLD_NER_CAPITAL")
    private Double alldNerCapital;

    @Column(name = "ALLO_OBJ_CODE")
    private String alloObjCode;

    @Column(name = "ALLO_SUBOBJ_CODE")
    private String alloSubObjCode;

    @Column(name = "ALLO_SUB_SUBOBJ_CODE")
    private String alloSubSubObjCode;

    @Column(name = "ALLO_PREV_YR_BUG")
    private String alloPrevYrBug;

    @Column(name = "ALLO_CURR_YR_PROJ")
    private String alloCurrYrProj;

    @Column(name = "ALLO_BUD_ALLOC")
    private String alloBudAlloc;

    @Column(name = "ALLO_DDO_ALLOC")
    private String alloDdoAlloc;

	public Long getAlldId() {
		return alldId;
	}

	public void setAlldId(Long alldId) {
		this.alldId = alldId;
	}

	public String getWfoId() {
		return wfoId;
	}

	public void setWfoId(String wfoId) {
		this.wfoId = wfoId;
	}

	public Long getAlldHeadId() {
		return alldHeadId;
	}

	public void setAlldHeadId(Long alldHeadId) {
		this.alldHeadId = alldHeadId;
	}

	public Double getAlldPlan() {
		return alldPlan;
	}

	public void setAlldPlan(Double alldPlan) {
		this.alldPlan = alldPlan;
	}

	public Double getAlldNonPlan() {
		return alldNonPlan;
	}

	public void setAlldNonPlan(Double alldNonPlan) {
		this.alldNonPlan = alldNonPlan;
	}

	public String getAlldRemark() {
		return alldRemark;
	}

	public void setAlldRemark(String alldRemark) {
		this.alldRemark = alldRemark;
	}

	public String getAlldHeadCheck() {
		return alldHeadCheck;
	}

	public void setAlldHeadCheck(String alldHeadCheck) {
		this.alldHeadCheck = alldHeadCheck;
	}

	public Double getAlldNerRevenue() {
		return alldNerRevenue;
	}

	public void setAlldNerRevenue(Double alldNerRevenue) {
		this.alldNerRevenue = alldNerRevenue;
	}

	public Double getAlldNerCapital() {
		return alldNerCapital;
	}

	public void setAlldNerCapital(Double alldNerCapital) {
		this.alldNerCapital = alldNerCapital;
	}

	public String getAlloObjCode() {
		return alloObjCode;
	}

	public void setAlloObjCode(String alloObjCode) {
		this.alloObjCode = alloObjCode;
	}

	public String getAlloSubObjCode() {
		return alloSubObjCode;
	}

	public void setAlloSubObjCode(String alloSubObjCode) {
		this.alloSubObjCode = alloSubObjCode;
	}

	public String getAlloSubSubObjCode() {
		return alloSubSubObjCode;
	}

	public void setAlloSubSubObjCode(String alloSubSubObjCode) {
		this.alloSubSubObjCode = alloSubSubObjCode;
	}

	public String getAlloPrevYrBug() {
		return alloPrevYrBug;
	}

	public void setAlloPrevYrBug(String alloPrevYrBug) {
		this.alloPrevYrBug = alloPrevYrBug;
	}

	public String getAlloCurrYrProj() {
		return alloCurrYrProj;
	}

	public void setAlloCurrYrProj(String alloCurrYrProj) {
		this.alloCurrYrProj = alloCurrYrProj;
	}

	public String getAlloBudAlloc() {
		return alloBudAlloc;
	}

	public void setAlloBudAlloc(String alloBudAlloc) {
		this.alloBudAlloc = alloBudAlloc;
	}

	public String getAlloDdoAlloc() {
		return alloDdoAlloc;
	}

	public void setAlloDdoAlloc(String alloDdoAlloc) {
		this.alloDdoAlloc = alloDdoAlloc;
	}
    
    
}
