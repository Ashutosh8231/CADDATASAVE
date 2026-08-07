package com.cag.datasave.model.bio;

import java.util.Date;

import jakarta.persistence.*;

@Entity
@Table(name = "AUGMS_LOCATION_NEW", schema = "AUGMENT_DATA")
public class Location {

    @Id
    @Column(name = "LOCATIONID", nullable = false, length = 100)
    private String locationId;

    @Column(name = "LOCATIONNAME", nullable = false, length = 255)
    private String locationName;

    @Column(name = "COMMENTS", length = 255)
    private String comments;

    @Column(name = "STATEID", length = 100)
    private String stateId;

    @Column(name = "CREATEDBY", nullable = false, length = 100)
    private String createdBy;

    @Column(name = "MODIFIEDBY", length = 100)
    private String modifiedBy;

    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "CREATEDON")
    private Date createdOn;

    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "MODIFIEDON")
    private Date modifiedOn;

    @Column(name = "LOCATION_ADDRESS", length = 255)
    private String locationAddress;

    @Column(name = "LOCATION_PINCODE", length = 255)
    private String locationPincode;

    @Temporal(TemporalType.DATE)
    @Column(name = "START_DATE")
    private Date startDate;

    @Temporal(TemporalType.DATE)
    @Column(name = "END_DATE")
    private Date endDate;

    @Column(name = "LOCATION_DIST_ID")
    private Long locationDistId;

    @Column(name = "REGIONID", length = 25)
    private String regionId;

    @Column(name = "LOCATION_STAT_CITY_ID")
    private Long locationStatCityId;

    @Column(name = "IS_BUDGET_OFFICE", length = 100)
    private String isBudgetOffice = "Y";

	public String getLocationId() {
		return locationId;
	}

	public void setLocationId(String locationId) {
		this.locationId = locationId;
	}

	public String getLocationName() {
		return locationName;
	}

	public void setLocationName(String locationName) {
		this.locationName = locationName;
	}

	public String getComments() {
		return comments;
	}

	public void setComments(String comments) {
		this.comments = comments;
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

	public String getLocationAddress() {
		return locationAddress;
	}

	public void setLocationAddress(String locationAddress) {
		this.locationAddress = locationAddress;
	}

	public String getLocationPincode() {
		return locationPincode;
	}

	public void setLocationPincode(String locationPincode) {
		this.locationPincode = locationPincode;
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

	public Long getLocationDistId() {
		return locationDistId;
	}

	public void setLocationDistId(Long locationDistId) {
		this.locationDistId = locationDistId;
	}

	public String getRegionId() {
		return regionId;
	}

	public void setRegionId(String regionId) {
		this.regionId = regionId;
	}

	public Long getLocationStatCityId() {
		return locationStatCityId;
	}

	public void setLocationStatCityId(Long locationStatCityId) {
		this.locationStatCityId = locationStatCityId;
	}

	public String getIsBudgetOffice() {
		return isBudgetOffice;
	}

	public void setIsBudgetOffice(String isBudgetOffice) {
		this.isBudgetOffice = isBudgetOffice;
	}
}
