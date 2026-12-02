package com.cag.datasave.model.bio;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import java.math.BigDecimal;

@Entity
@Table(name = "TL_IFMS_BUDGET_GRANT_DTL_2627", schema = "DEV_EGOV_DATA")
public class IfmsBudgetGrantDtl {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "BGD_ID")
    private Long bgdId;

    @Column(name = "WFOID", length = 100)
    private String wfoid;

    @Column(name = "BGD_HEAD_ID")
    private Long bgdHeadId;

    @Column(name = "BGD_PLAN")
    private BigDecimal bgdPlan;

    @Column(name = "BGD_NONPLAN")
    private BigDecimal bgdNonplan;

    @Column(name = "BGD_REMARK", length = 200)
    private String bgdRemark;

    @Column(name = "BGD_NER_REVENUE")
    private BigDecimal bgdNerRevenue;

    @Column(name = "BGD_NER_CAPITAL")
    private BigDecimal bgdNerCapital;

    @Column(name = "BGD_OBJ_CODE", length = 100)
    private String bgdObjCode;

    @Column(name = "BGD_SUPPLEMENTARY_1", length = 100)
    private String bgdSupplementary1;

    @Column(name = "BGD_SUPPLEMENTARY_2", length = 100)
    private String bgdSupplementary2;

    @Column(name = "BGD_SUPPLEMENTARY_3", length = 100)
    private String bgdSupplementary3;

    @Column(name = "BGD_BE_AMOUNT", length = 200)
    private String bgdBeAmount;

	public Long getBgdId() {
		return bgdId;
	}

	public void setBgdId(Long bgdId) {
		this.bgdId = bgdId;
	}

	public String getWfoid() {
		return wfoid;
	}

	public void setWfoid(String wfoid) {
		this.wfoid = wfoid;
	}

	public Long getBgdHeadId() {
		return bgdHeadId;
	}

	public void setBgdHeadId(Long bgdHeadId) {
		this.bgdHeadId = bgdHeadId;
	}

	public BigDecimal getBgdPlan() {
		return bgdPlan;
	}

	public void setBgdPlan(BigDecimal bgdPlan) {
		this.bgdPlan = bgdPlan;
	}

	public BigDecimal getBgdNonplan() {
		return bgdNonplan;
	}

	public void setBgdNonplan(BigDecimal bgdNonplan) {
		this.bgdNonplan = bgdNonplan;
	}

	public String getBgdRemark() {
		return bgdRemark;
	}

	public void setBgdRemark(String bgdRemark) {
		this.bgdRemark = bgdRemark;
	}

	public BigDecimal getBgdNerRevenue() {
		return bgdNerRevenue;
	}

	public void setBgdNerRevenue(BigDecimal bgdNerRevenue) {
		this.bgdNerRevenue = bgdNerRevenue;
	}

	public BigDecimal getBgdNerCapital() {
		return bgdNerCapital;
	}

	public void setBgdNerCapital(BigDecimal bgdNerCapital) {
		this.bgdNerCapital = bgdNerCapital;
	}

	public String getBgdObjCode() {
		return bgdObjCode;
	}

	public void setBgdObjCode(String bgdObjCode) {
		this.bgdObjCode = bgdObjCode;
	}

	public String getBgdSupplementary1() {
		return bgdSupplementary1;
	}

	public void setBgdSupplementary1(String bgdSupplementary1) {
		this.bgdSupplementary1 = bgdSupplementary1;
	}

	public String getBgdSupplementary2() {
		return bgdSupplementary2;
	}

	public void setBgdSupplementary2(String bgdSupplementary2) {
		this.bgdSupplementary2 = bgdSupplementary2;
	}

	public String getBgdSupplementary3() {
		return bgdSupplementary3;
	}

	public void setBgdSupplementary3(String bgdSupplementary3) {
		this.bgdSupplementary3 = bgdSupplementary3;
	}

	public String getBgdBeAmount() {
		return bgdBeAmount;
	}

	public void setBgdBeAmount(String bgdBeAmount) {
		this.bgdBeAmount = bgdBeAmount;
	}

    
}