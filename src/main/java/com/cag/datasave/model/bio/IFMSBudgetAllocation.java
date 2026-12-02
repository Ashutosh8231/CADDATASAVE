package com.cag.datasave.model.bio;

import java.util.Date;

import jakarta.persistence.*;

@Entity
@Table(name = "TT_IFMS_BUDGET_ALLOCATION_2627_PROD", schema = "DEV_EGOV_DATA")
public class IFMSBudgetAllocation {
    @Id
    @Column(name = "WFOID")
    private String wfoId;

    @Column(name = "ALLO_REFERENCE_NO")
    private String alloReferenceNo;

//    @ManyToOne(fetch = FetchType.LAZY)
//    @JoinColumn(name = "ALLO_FIN_ID")
    @Column(name = "ALLO_FIN_ID")
    private Long alloFinId;
    
    @Column(name = "ALLO_OU_REGN_ID")
    private String alloOuRegnId;

    @Column(name = "ALLO_OU_STATE_UNIT")
    private String alloOuStateUnit;

    @Column(name = "ALLO_REQUEST_TYPE")
    private String alloRequestType;

    @Temporal(TemporalType.DATE)
    @Column(name = "ALLO_GRANT_REF_DATE")
    private Date alloGrantRefDate;

    @Column(name = "ALLO_APPROVE_REF_CODE")
    private String alloApproveRefCode;

    @Column(name = "ALLO_MINORHD_CODE")
    private String alloMinorHdCode;

    @Column(name = "ALLO_DETAIL_HEAD")
    private String alloDetailHead;

    @Column(name = "ALLO_GRANT_NO")
    private String alloGrantNo;

    @Column(name = "ALLO_SUBMAJORHD_CODE")
    private String alloSubMajorHdCode;

    @Column(name = "ALLO_SUBHD_CODE")
    private String alloSubHdCode;

    @Column(name = "ALLO_MAJORHD_CODE")
    private String alloMajorHdCode;

    @Column(name = "ALLO_GROUP_CODE")
    private String alloGroupCode;

    @Column(name = "ALLO_DDO_NAME")
    private String alloDdoName;

    @Column(name = "ALLO_CAT_CODE")
    private String alloCatCode;

    @Column(name = "ALLO_OUID_PARENT")
    private String alloOuIdParent;

    @Column(name = "BUDGET_ALLOC_TYPE")
    private String budgetAllocType;

    @Column(name = "ALLOC_REQ_COUNT")
    private Long allocReqCount;

    @Column(name = "FIELD_WFOID")
    private String fieldWfoId;
    
    @Column(name = "IS_BRANCH")
    private String isBranch;
    
    @Column(name = "ALLOTTED_ID", length = 50)
    private String allottedId;

	public String getWfoId() {
		return wfoId;
	}

	public void setWfoId(String wfoId) {
		this.wfoId = wfoId;
	}

	public String getAlloReferenceNo() {
		return alloReferenceNo;
	}

	public void setAlloReferenceNo(String alloReferenceNo) {
		this.alloReferenceNo = alloReferenceNo;
	}


	public Long getAlloFinId() {
		return alloFinId;
	}

	public void setAlloFinId(Long alloFinId) {
		this.alloFinId = alloFinId;
	}

	public String getAlloOuRegnId() {
		return alloOuRegnId;
	}

	public void setAlloOuRegnId(String alloOuRegnId) {
		this.alloOuRegnId = alloOuRegnId;
	}

	public String getAlloOuStateUnit() {
		return alloOuStateUnit;
	}

	public void setAlloOuStateUnit(String alloOuStateUnit) {
		this.alloOuStateUnit = alloOuStateUnit;
	}

	public String getAlloRequestType() {
		return alloRequestType;
	}

	public void setAlloRequestType(String alloRequestType) {
		this.alloRequestType = alloRequestType;
	}

	public Date getAlloGrantRefDate() {
		return alloGrantRefDate;
	}

	public void setAlloGrantRefDate(Date alloGrantRefDate) {
		this.alloGrantRefDate = alloGrantRefDate;
	}

	public String getAlloApproveRefCode() {
		return alloApproveRefCode;
	}

	public void setAlloApproveRefCode(String alloApproveRefCode) {
		this.alloApproveRefCode = alloApproveRefCode;
	}

	public String getAlloMinorHdCode() {
		return alloMinorHdCode;
	}

	public void setAlloMinorHdCode(String alloMinorHdCode) {
		this.alloMinorHdCode = alloMinorHdCode;
	}

	public String getAlloDetailHead() {
		return alloDetailHead;
	}

	public void setAlloDetailHead(String alloDetailHead) {
		this.alloDetailHead = alloDetailHead;
	}

	public String getAlloGrantNo() {
		return alloGrantNo;
	}

	public void setAlloGrantNo(String alloGrantNo) {
		this.alloGrantNo = alloGrantNo;
	}

	public String getAlloSubMajorHdCode() {
		return alloSubMajorHdCode;
	}

	public void setAlloSubMajorHdCode(String alloSubMajorHdCode) {
		this.alloSubMajorHdCode = alloSubMajorHdCode;
	}

	public String getAlloSubHdCode() {
		return alloSubHdCode;
	}

	public void setAlloSubHdCode(String alloSubHdCode) {
		this.alloSubHdCode = alloSubHdCode;
	}

	public String getAlloMajorHdCode() {
		return alloMajorHdCode;
	}

	public void setAlloMajorHdCode(String alloMajorHdCode) {
		this.alloMajorHdCode = alloMajorHdCode;
	}

	public String getAlloGroupCode() {
		return alloGroupCode;
	}

	public void setAlloGroupCode(String alloGroupCode) {
		this.alloGroupCode = alloGroupCode;
	}

	public String getAlloDdoName() {
		return alloDdoName;
	}

	public void setAlloDdoName(String alloDdoName) {
		this.alloDdoName = alloDdoName;
	}

	public String getAlloCatCode() {
		return alloCatCode;
	}

	public void setAlloCatCode(String alloCatCode) {
		this.alloCatCode = alloCatCode;
	}

	public String getAlloOuIdParent() {
		return alloOuIdParent;
	}

	public void setAlloOuIdParent(String alloOuIdParent) {
		this.alloOuIdParent = alloOuIdParent;
	}

	public String getBudgetAllocType() {
		return budgetAllocType;
	}

	public void setBudgetAllocType(String budgetAllocType) {
		this.budgetAllocType = budgetAllocType;
	}

	public Long getAllocReqCount() {
		return allocReqCount;
	}

	public void setAllocReqCount(Long allocReqCount) {
		this.allocReqCount = allocReqCount;
	}

	public String getFieldWfoId() {
		return fieldWfoId;
	}

	public void setFieldWfoId(String fieldWfoId) {
		this.fieldWfoId = fieldWfoId;
	}

	public String getIsBranch() {
		return isBranch;
	}

	public void setIsBranch(String isBranch) {
		this.isBranch = isBranch;
	}

	public String getAllottedId() {
		return allottedId;
	}

	public void setAllottedId(String allottedId) {
		this.allottedId = allottedId;
	}
}
