package com.cag.datasave.model.bio;

import java.util.Date;

import jakarta.persistence.*;

@Entity
@Table(name = "TM_HRMS_STATE", schema = "DEV_EGOV_DATA")
public class StateMaster {

    @Id
    @Column(name = "STAT_ID", nullable = false)
    private Long id;

    @Column(name = "STAT_CODE", length = 50, nullable = false)
    private String stateCode;

    @Column(name = "STAT_NAME", length = 50)
    private String stateName;

    @Column(name = "STAT_CNTR_ID")
    private Long countryId;

    @Column(name = "START_DATE")
    @Temporal(TemporalType.DATE)
    private Date startDate;

    @Column(name = "END_DATE")
    @Temporal(TemporalType.DATE)
    private Date endDate;

    @Column(name = "STATEID", length = 50)
    private String stateId;

    @Column(name = "CREATEDBY", length = 100)
    private String createdBy;

    @Column(name = "MODIFIEDBY", length = 100)
    private String modifiedBy;

    @Column(name = "CREATEDON")
    @Temporal(TemporalType.DATE)
    private Date createdOn;

    @Column(name = "MODIFIEDON")
    @Temporal(TemporalType.DATE)
    private Date modifiedOn;

    @Column(name = "STAT_NAME_HINDI", columnDefinition = "NVARCHAR2(255)")
    private String stateNameHindi;
    
    @Column(name="OLD_STATE_ID",length=100)
    private long oldStateId;

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getStateCode() {
		return stateCode;
	}

	public void setStateCode(String stateCode) {
		this.stateCode = stateCode;
	}

	public String getStateName() {
		return stateName;
	}

	public void setStateName(String stateName) {
		this.stateName = stateName;
	}

	public Long getCountryId() {
		return countryId;
	}

	public void setCountryId(Long countryId) {
		this.countryId = countryId;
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

	public String getStateId() {
		return stateId;
	}

	public void setStateId(String stateId) {
		this.stateId = stateId;
	}

	public String getCreatedBy() {
		return createdBy;
	}

	public void setCreatedBy(String createdBy) {
		this.createdBy = createdBy;
	}

	public String getModifiedBy() {
		return modifiedBy;
	}

	public void setModifiedBy(String modifiedBy) {
		this.modifiedBy = modifiedBy;
	}

	public Date getCreatedOn() {
		return createdOn;
	}

	public void setCreatedOn(Date createdOn) {
		this.createdOn = createdOn;
	}

	public Date getModifiedOn() {
		return modifiedOn;
	}

	public void setModifiedOn(Date modifiedOn) {
		this.modifiedOn = modifiedOn;
	}

	public String getStateNameHindi() {
		return stateNameHindi;
	}

	public void setStateNameHindi(String stateNameHindi) {
		this.stateNameHindi = stateNameHindi;
	}
    
    
}
