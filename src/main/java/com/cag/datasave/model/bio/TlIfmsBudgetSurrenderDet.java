package com.cag.datasave.model.bio;

import javax.annotation.processing.Generated;

import jakarta.persistence.*;

@Entity
@Table(name = "TL_IFMS_BUDGET_SURRENDER_DET_2627_PROD", schema = "DEV_EGOV_DATA")
public class TlIfmsBudgetSurrenderDet {

    @Id
    @Column(name = "BSTD_ID")
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Long bstdId;

    @Column(name = "WFOID")
    private String wfoid;

    @Column(name = "BSTD_OBJ_CODE")
    private String bstdObjCode;

    @Column(name = "BSTD_SUB_OBJ_CODE")
    private String bstdSubObjCode;

    @Column(name = "BSTD_SUB_SUBOBJ_CODE")
    private String bstdSubSubobjCode;

    @Column(name = "BSTD_AMOUNT")
    private String bstdAmount;

    @Column(name = "BSTD_REMARK")
    private String bstdRemark;

    @Column(name = "BSTD_AMOUNT_HQ")
    private String bstdAmountHq;

    @Column(name = "BSTD_AMOUNT_SAO")
    private String bstdAmountSao;

    @Column(name = "BSTD_AMOUNT_ACN")
    private String bstdAmountAcn;

	public Long getBstdId() {
		return bstdId;
	}

	public void setBstdId(Long bstdId) {
		this.bstdId = bstdId;
	}

	public String getWfoid() {
		return wfoid;
	}

	public void setWfoid(String wfoid) {
		this.wfoid = wfoid;
	}

	public String getBstdObjCode() {
		return bstdObjCode;
	}

	public void setBstdObjCode(String bstdObjCode) {
		this.bstdObjCode = bstdObjCode;
	}

	public String getBstdSubObjCode() {
		return bstdSubObjCode;
	}

	public void setBstdSubObjCode(String bstdSubObjCode) {
		this.bstdSubObjCode = bstdSubObjCode;
	}

	public String getBstdSubSubobjCode() {
		return bstdSubSubobjCode;
	}

	public void setBstdSubSubobjCode(String bstdSubSubobjCode) {
		this.bstdSubSubobjCode = bstdSubSubobjCode;
	}

	public String getBstdAmount() {
		return bstdAmount;
	}

	public void setBstdAmount(String bstdAmount) {
		this.bstdAmount = bstdAmount;
	}

	public String getBstdRemark() {
		return bstdRemark;
	}

	public void setBstdRemark(String bstdRemark) {
		this.bstdRemark = bstdRemark;
	}

	public String getBstdAmountHq() {
		return bstdAmountHq;
	}

	public void setBstdAmountHq(String bstdAmountHq) {
		this.bstdAmountHq = bstdAmountHq;
	}

	public String getBstdAmountSao() {
		return bstdAmountSao;
	}

	public void setBstdAmountSao(String bstdAmountSao) {
		this.bstdAmountSao = bstdAmountSao;
	}

	public String getBstdAmountAcn() {
		return bstdAmountAcn;
	}

	public void setBstdAmountAcn(String bstdAmountAcn) {
		this.bstdAmountAcn = bstdAmountAcn;
	}
    
    
    
}
