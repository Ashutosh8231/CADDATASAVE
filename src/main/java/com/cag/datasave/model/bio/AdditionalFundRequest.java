package com.cag.datasave.model.bio;

import java.time.LocalDateTime;

import jakarta.persistence.*;

@Entity
@Table(name = "TT_IFMS_ADDITIONAL_FUND_REQUEST_2627_PROD",schema = "DEV_EGOV_DATA")
public class AdditionalFundRequest {

    @Id
    @Column(name = "WFOID", length = 100)
    private String wfoid;

    @Column(name = "AFR_REF_NO", nullable = false, length = 100)
    private String afrRefNo;

    @Column(name = "AFR_FIN_ID")
    private Long afrFinId;

    @Column(name = "AFR_DETAIL_HEAD", length = 20)
    private String afrDetailHead;

    @Column(name = "AFR_FIELD_OFFICE_ID", length = 20)
    private String afrFieldOfficeId;

    @Column(name = "AFR_BRANCH_OFFICE_ID", length = 20)
    private String afrBranchOfficeId;

    @Column(name = "AFR_GRANT_NO", length = 20)
    private String afrGrantNo;

    @Column(name = "AFR_MAJORHD_CODE", length = 20)
    private String afrMajorhdCode;

    @Column(name = "AFR_SUB_MAJORHD_CODE", length = 20)
    private String afrSubMajorhdCode;

    @Column(name = "AFR_MINOR_CODE", length = 20)
    private String afrMinorCode;

    @Column(name = "AFR_CAT_ID", length = 20)
    private String afrCatId;

    @Column(name = "AFR_SUB_HEAD_ID", length = 20)
    private String afrSubHeadId;

    @Column(name = "AFR_GROUP_ID", length = 20)
    private String afrGroupId;

    @Column(name = "AFR_SUBMITTED_ON")
    private LocalDateTime afrSubmittedOn;

    @Column(name = "AFR_OU_REGN_ID", length = 20)
    private String afrOuRegnId;

    @Column(name = "AFR_SANCTION_LETTER", length = 200)
    private String afrSanctionLetter;

    @Column(name = "AFR_SANCTION_DATE", length = 100)
    private String afrSanctionDate;

    @Column(name = "AFR_FORWARD_TO", length = 100)
    private String afrForwardTo;

    @Column(name = "AFR_CNSLD_WFOID", length = 100)
    private String afrCnsldWfoid;

    @Column(name = "AFR_CNSLD_REF", length = 100)
    private String afrCnsldRef;

    @Column(name = "AFR_IS_ALLOTED", length = 1)
    private String afrIsAlloted;

    @Column(name = "AFR_FORWARD_TO_SAO", length = 100)
    private String afrForwardToSao;

    @Column(name = "AFR_IS_DIRECT", length = 1)
    private String afrIsDirect;

    @Column(name = "AFR_SUBMITTED_BY", length = 50)
    private String afrSubmittedBy;
    
    @Column(name = "ALLOTTED_ID", length = 50)
    private String allottedId;

	public String getWfoid() {
		return wfoid;
	}

	public void setWfoid(String wfoid) {
		this.wfoid = wfoid;
	}

	public String getAfrRefNo() {
		return afrRefNo;
	}

	public void setAfrRefNo(String afrRefNo) {
		this.afrRefNo = afrRefNo;
	}

	public Long getAfrFinId() {
		return afrFinId;
	}

	public void setAfrFinId(Long afrFinId) {
		this.afrFinId = afrFinId;
	}

	public String getAfrDetailHead() {
		return afrDetailHead;
	}

	public void setAfrDetailHead(String afrDetailHead) {
		this.afrDetailHead = afrDetailHead;
	}

	public String getAfrFieldOfficeId() {
		return afrFieldOfficeId;
	}

	public void setAfrFieldOfficeId(String afrFieldOfficeId) {
		this.afrFieldOfficeId = afrFieldOfficeId;
	}

	public String getAfrBranchOfficeId() {
		return afrBranchOfficeId;
	}

	public void setAfrBranchOfficeId(String afrBranchOfficeId) {
		this.afrBranchOfficeId = afrBranchOfficeId;
	}

	public String getAfrGrantNo() {
		return afrGrantNo;
	}

	public void setAfrGrantNo(String afrGrantNo) {
		this.afrGrantNo = afrGrantNo;
	}

	public String getAfrMajorhdCode() {
		return afrMajorhdCode;
	}

	public void setAfrMajorhdCode(String afrMajorhdCode) {
		this.afrMajorhdCode = afrMajorhdCode;
	}

	public String getAfrSubMajorhdCode() {
		return afrSubMajorhdCode;
	}

	public void setAfrSubMajorhdCode(String afrSubMajorhdCode) {
		this.afrSubMajorhdCode = afrSubMajorhdCode;
	}

	public String getAfrMinorCode() {
		return afrMinorCode;
	}

	public void setAfrMinorCode(String afrMinorCode) {
		this.afrMinorCode = afrMinorCode;
	}

	public String getAfrCatId() {
		return afrCatId;
	}

	public void setAfrCatId(String afrCatId) {
		this.afrCatId = afrCatId;
	}

	public String getAfrSubHeadId() {
		return afrSubHeadId;
	}

	public void setAfrSubHeadId(String afrSubHeadId) {
		this.afrSubHeadId = afrSubHeadId;
	}

	public String getAfrGroupId() {
		return afrGroupId;
	}

	public void setAfrGroupId(String afrGroupId) {
		this.afrGroupId = afrGroupId;
	}

	public LocalDateTime getAfrSubmittedOn() {
		return afrSubmittedOn;
	}

	public void setAfrSubmittedOn(LocalDateTime afrSubmittedOn) {
		this.afrSubmittedOn = afrSubmittedOn;
	}

	public String getAfrOuRegnId() {
		return afrOuRegnId;
	}

	public void setAfrOuRegnId(String afrOuRegnId) {
		this.afrOuRegnId = afrOuRegnId;
	}

	public String getAfrSanctionLetter() {
		return afrSanctionLetter;
	}

	public void setAfrSanctionLetter(String afrSanctionLetter) {
		this.afrSanctionLetter = afrSanctionLetter;
	}

	public String getAfrSanctionDate() {
		return afrSanctionDate;
	}

	public void setAfrSanctionDate(String afrSanctionDate) {
		this.afrSanctionDate = afrSanctionDate;
	}

	public String getAfrForwardTo() {
		return afrForwardTo;
	}

	public void setAfrForwardTo(String afrForwardTo) {
		this.afrForwardTo = afrForwardTo;
	}

	public String getAfrCnsldWfoid() {
		return afrCnsldWfoid;
	}

	public void setAfrCnsldWfoid(String afrCnsldWfoid) {
		this.afrCnsldWfoid = afrCnsldWfoid;
	}

	public String getAfrCnsldRef() {
		return afrCnsldRef;
	}

	public void setAfrCnsldRef(String afrCnsldRef) {
		this.afrCnsldRef = afrCnsldRef;
	}

	public String getAfrIsAlloted() {
		return afrIsAlloted;
	}

	public void setAfrIsAlloted(String afrIsAlloted) {
		this.afrIsAlloted = afrIsAlloted;
	}

	public String getAfrForwardToSao() {
		return afrForwardToSao;
	}

	public void setAfrForwardToSao(String afrForwardToSao) {
		this.afrForwardToSao = afrForwardToSao;
	}

	public String getAfrIsDirect() {
		return afrIsDirect;
	}

	public void setAfrIsDirect(String afrIsDirect) {
		this.afrIsDirect = afrIsDirect;
	}

	public String getAfrSubmittedBy() {
		return afrSubmittedBy;
	}

	public void setAfrSubmittedBy(String afrSubmittedBy) {
		this.afrSubmittedBy = afrSubmittedBy;
	}

	public String getAllottedId() {
		return allottedId;
	}

	public void setAllottedId(String allottedId) {
		this.allottedId = allottedId;
	}


    
}