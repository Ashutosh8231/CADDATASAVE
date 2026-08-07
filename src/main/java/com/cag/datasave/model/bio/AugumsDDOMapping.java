package com.cag.datasave.model.bio;


import jakarta.persistence.*;
import java.util.Date;

@Entity
@Table(name = "AUGMS_DDO_DATA_MAPPING", schema = "AUGMENT_DATA")
public class AugumsDDOMapping {

    @Id
    @Column(name = "DDOID", nullable = false, length = 100)
    private String ddoId;
   
	@Column(name = "OUID", length = 100)
    private String ouId;

    @Column(name = "DDONAME", nullable = false, length = 300) 
    private String ouName;

    @Column(name = "OUPARENT", length = 100)
    private String ouParent;

    @Column(name = "OUTYPEID",length = 100)
    private String ouTypeId;

    @Column(name = "LOCATIONID",length = 100)
    private String locationId;

    @Column(name = "CALENDARID",  length = 100)
    private String calendarId;

    @Column(name = "SHIFTID", length = 100)
    private String shiftId;

    @Column(name = "STATEID", length = 100)
    private String stateId;

    @Column(name = "CREATEDBY",  length = 100)
    private String createdBy;

    @Column(name = "MODIFIEDBY", length = 100)
    private String modifiedBy;

    @Column(name = "COMMENTS", length = 1000)
    private String comments;

    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "CREATEDON")
    private Date createdOn;

    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "MODIFIEDON")
    private Date modifiedOn;

    @Column(name = "OU_SHORT_NAME", length = 255)
    private String ouShortName;

    @Column(name = "OFFICE_ID", length = 255)
    private String officeId;

    @Temporal(TemporalType.DATE)
    @Column(name = "START_DATE")
    private Date startDate;

    @Temporal(TemporalType.DATE)
    @Column(name = "END_DATE")
    private Date endDate;

    @Column(name = "OU_HEAD_ID", length = 255)
    private String ouHeadId;

    @Column(name = "IS_BUDGET_OFFICE", length = 10)
    private String isBudgetOffice;

    @Column(name = "REGION_ID", length = 255)
    private String regionId;

    @Column(name = "OUNAME_HINDI", length = 255)
    private String ouNameHindi;

    @Column(name = "STATE_UNIT", length = 100)
    private String stateUnit;

    @Column(name = "DETAIL_HEAD", length = 20)
    private String detailHead;

    @Column(name = "DDO_TYPE", length = 20)
    private String ddoType;

	public String getOuId() {
		return ouId;
	}

	public void setOuId(String ouId) {
		this.ouId = ouId;
	}

	public String getOuName() {
		return ouName;
	}

	public void setOuName(String ouName) {
		this.ouName = ouName;
	}

	public String getOuParent() {
		return ouParent;
	}

	public void setOuParent(String ouParent) {
		this.ouParent = ouParent;
	}

	public String getOuTypeId() {
		return ouTypeId;
	}

	public void setOuTypeId(String ouTypeId) {
		this.ouTypeId = ouTypeId;
	}

	public String getLocationId() {
		return locationId;
	}

	public void setLocationId(String locationId) {
		this.locationId = locationId;
	}

	public String getCalendarId() {
		return calendarId;
	}

	public void setCalendarId(String calendarId) {
		this.calendarId = calendarId;
	}

	public String getShiftId() {
		return shiftId;
	}

	public void setShiftId(String shiftId) {
		this.shiftId = shiftId;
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

	public String getComments() {
		return comments;
	}

	public void setComments(String comments) {
		this.comments = comments;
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

	public String getOuShortName() {
		return ouShortName;
	}

	public void setOuShortName(String ouShortName) {
		this.ouShortName = ouShortName;
	}

	public String getOfficeId() {
		return officeId;
	}

	public void setOfficeId(String officeId) {
		this.officeId = officeId;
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

	public String getOuHeadId() {
		return ouHeadId;
	}

	public void setOuHeadId(String ouHeadId) {
		this.ouHeadId = ouHeadId;
	}

	public String getIsBudgetOffice() {
		return isBudgetOffice;
	}

	public void setIsBudgetOffice(String isBudgetOffice) {
		this.isBudgetOffice = isBudgetOffice;
	}

	public String getRegionId() {
		return regionId;
	}

	public void setRegionId(String regionId) {
		this.regionId = regionId;
	}

	public String getOuNameHindi() {
		return ouNameHindi;
	}

	public void setOuNameHindi(String ouNameHindi) {
		this.ouNameHindi = ouNameHindi;
	}

	public String getStateUnit() {
		return stateUnit;
	}

	public void setStateUnit(String stateUnit) {
		this.stateUnit = stateUnit;
	}

	public String getDetailHead() {
		return detailHead;
	}

	public void setDetailHead(String detailHead) {
		this.detailHead = detailHead;
	}

	public String getDdoType() {
		return ddoType;
	}

	public void setDdoType(String ddoType) {
		this.ddoType = ddoType;
	}
	  public String getDdoId() {
			return ddoId;
		}

		public void setDdoId(String ddoId) {
			this.ddoId = ddoId;
		}

  }