package com.cag.datasave.model.bio;

import jakarta.persistence.*;
import java.util.Date;

@Entity
@Table(name = "TM_HRMS_STATE_CITY_JOIN", schema = "DEV_EGOV_DATA")
public class HrmsStateCityJoinData {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "SCJ_ID")
    private Long scjId;

    @Column(name = "SCJ_CITY_ID")
    private Long scjCityId;

    @Column(name = "SCJ_STAT_ID")
    private Long scjStatId;

    @Temporal(TemporalType.DATE)
    @Column(name = "START_DATE")
    private Date startDate;

    @Temporal(TemporalType.DATE)
    @Column(name = "END_DATE")
    private Date endDate;

    @Column(name = "STATEID", length = 50)
    private String stateId;

    @Column(name = "CREATEDBY", length = 100)
    private String createdBy;

    @Column(name = "MODIFIEDBY", length = 100)
    private String modifiedBy;

    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "CREATEDON")
    private Date createdOn;

    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "MODIFIEDON")
    private Date modifiedOn;
    
    @Column(name = "NEW_SCJ_STAT_ID")
    private Long newScjStatId;
    
    // Getters and Setters
    public Long getScjId() {
        return scjId;
    }

    public void setScjId(Long scjId) {
        this.scjId = scjId;
    }

    public Long getScjCityId() {
        return scjCityId;
    }

    public void setScjCityId(Long scjCityId) {
        this.scjCityId = scjCityId;
    }

    public Long getScjStatId() {
        return scjStatId;
    }

    public void setScjStatId(Long scjStatId) {
        this.scjStatId = scjStatId;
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

	public Long getNewScjStatId() {
		return newScjStatId;
	}

	public void setNewScjStatId(Long newScjStatId) {
		this.newScjStatId = newScjStatId;
	}
    
}
