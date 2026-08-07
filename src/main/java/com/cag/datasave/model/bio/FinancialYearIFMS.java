package com.cag.datasave.model.bio;

import java.util.Date;

import jakarta.persistence.*;

@Entity
@Table(name = "TM_IFMS_FINANCIAL_YEAR", schema = "DEV_EGOV_DATA")
public class FinancialYearIFMS {
    @Id
    @Column(name = "FIN_ID")
    private Long finId;

    @Column(name = "FIN_CODE")
    private String finCode;

    @Temporal(TemporalType.DATE)
    @Column(name = "START_DATE")
    private Date startDate;

    @Temporal(TemporalType.DATE)
    @Column(name = "END_DATE")
    private Date endDate;

    @Temporal(TemporalType.DATE)
    @Column(name = "CREATEDON")
    private Date createdOn;

    @Column(name = "CREATEDBY")
    private String createdBy;

    @Temporal(TemporalType.DATE)
    @Column(name = "MODIFIEDON")
    private Date modifiedOn;

    @Column(name = "MODIFIEDBY")
    private String modifiedBy;

    @Column(name = "STATEID")
    private String stateId;

    @Column(name = "ASSESSMENT_YR")
    private String assessmentYr;

    @Column(name = "VOTE_ON_ACCOUNT")
    private String voteOnAccount;

    @Column(name = "YEAR")
    private String year;

	public Long getFinId() {
		return finId;
	}

	public void setFinId(Long finId) {
		this.finId = finId;
	}

	public String getFinCode() {
		return finCode;
	}

	public void setFinCode(String finCode) {
		this.finCode = finCode;
	}

	public Date getStartDate() {
		return startDate;
	}

	public void setStartDate(Date startDate) {
		this.startDate = startDate;
	}

	public Date getEndDate() {
		return endDate;
	}

	public void setEndDate(Date endDate) {
		this.endDate = endDate;
	}

	public Date getCreatedOn() {
		return createdOn;
	}

	public void setCreatedOn(Date createdOn) {
		this.createdOn = createdOn;
	}

	public String getCreatedBy() {
		return createdBy;
	}

	public void setCreatedBy(String createdBy) {
		this.createdBy = createdBy;
	}

	public Date getModifiedOn() {
		return modifiedOn;
	}

	public void setModifiedOn(Date modifiedOn) {
		this.modifiedOn = modifiedOn;
	}

	public String getModifiedBy() {
		return modifiedBy;
	}

	public void setModifiedBy(String modifiedBy) {
		this.modifiedBy = modifiedBy;
	}

	public String getStateId() {
		return stateId;
	}

	public void setStateId(String stateId) {
		this.stateId = stateId;
	}

	public String getAssessmentYr() {
		return assessmentYr;
	}

	public void setAssessmentYr(String assessmentYr) {
		this.assessmentYr = assessmentYr;
	}

	public String getVoteOnAccount() {
		return voteOnAccount;
	}

	public void setVoteOnAccount(String voteOnAccount) {
		this.voteOnAccount = voteOnAccount;
	}

	public String getYear() {
		return year;
	}

	public void setYear(String year) {
		this.year = year;
	}
    
    
}
