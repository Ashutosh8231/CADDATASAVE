package com.cag.datasave.model.bio;

import java.util.Date;
import jakarta.persistence.*;

@Entity
@Table(name = "TM_HRMS_BLOOD_GROUP", schema = "DEV_EGOV_DATA")
public class BloodGroupMaster {

    @Id
    @Column(name = "BLD_GROUP_ID", nullable = false)
    private Long id;

    @Column(name = "BLD_GROUP_CODE", length = 100)
    private String bloodGroupCode;

    @Column(name = "BLD_GROUP_NAME", length = 100)
    private String bloodGroupName;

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

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getBloodGroupCode() {
		return bloodGroupCode;
	}

	public void setBloodGroupCode(String bloodGroupCode) {
		this.bloodGroupCode = bloodGroupCode;
	}

	public String getBloodGroupName() {
		return bloodGroupName;
	}

	public void setBloodGroupName(String bloodGroupName) {
		this.bloodGroupName = bloodGroupName;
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
    
    
}