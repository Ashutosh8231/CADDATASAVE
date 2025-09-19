//package com.cag.datasave.model;
//
//import jakarta.persistence.*;
//import java.util.Date;
//
//@Entity
//@Table(name = "TM_HRMS_STATE", schema = "DEV_EGOV")
//public class State {
//
//    @Id
//    @Column(name = "STAT_ID")
//    private Long id;
//
//    @Column(name = "STAT_CODE", nullable = false, length = 50)
//    private String code;
//
//    @Column(name = "STAT_NAME", length = 50)
//    private String name;
//
//    @Column(name = "STAT_CNTR_ID")
//    private Long countryId;
//
//    @Temporal(TemporalType.DATE)
//    @Column(name = "START_DATE")
//    private Date startDate;
//
//    @Temporal(TemporalType.DATE)
//    @Column(name = "END_DATE")
//    private Date endDate;
//
//    @Column(name = "STATEID", length = 50)
//    private String stateId;
//
//    @Column(name = "CREATEDBY", length = 100)
//    private String createdBy;
//
//    @Column(name = "MODIFIEDBY", length = 100)
//    private String modifiedBy;
//
//    @Temporal(TemporalType.DATE)
//    @Column(name = "CREATEDON")
//    private Date createdOn;
//
//    @Temporal(TemporalType.DATE)
//    @Column(name = "MODIFIEDON")
//    private Date modifiedOn;
//
//    @Column(name = "STAT_NAME_HINDI", length = 255)
//    private String nameHindi;
//
//    // --- Getters & Setters ---
//    public Long getId() {
//        return id;
//    }
//
//    public void setId(Long id) {
//        this.id = id;
//    }
//
//    public String getCode() {
//        return code;
//    }
//
//    public void setCode(String code) {
//        this.code = code;
//    }
//
//    public String getName() {
//        return name;
//    }
//
//    public void setName(String name) {
//        this.name = name;
//    }
//
//    public Long getCountryId() {
//        return countryId;
//    }
//
//    public void setCountryId(Long countryId) {
//        this.countryId = countryId;
//    }
//
//    public Date getStartDate() {
//        return startDate;
//    }
//
//    public void setStartDate(Date startDate) {
//        this.startDate = startDate;
//    }
//
//    public Date getEndDate() {
//        return endDate;
//    }
//
//    public void setEndDate(Date endDate) {
//        this.endDate = endDate;
//    }
//
//    public String getStateId() {
//        return stateId;
//    }
//
//    public void setStateId(String stateId) {
//        this.stateId = stateId;
//    }
//
//    public String getCreatedBy() {
//        return createdBy;
//    }
//
//    public void setCreatedBy(String createdBy) {
//        this.createdBy = createdBy;
//    }
//
//    public String getModifiedBy() {
//        return modifiedBy;
//    }
//
//    public void setModifiedBy(String modifiedBy) {
//        this.modifiedBy = modifiedBy;
//    }
//
//    public Date getCreatedOn() {
//        return createdOn;
//    }
//
//    public void setCreatedOn(Date createdOn) {
//        this.createdOn = createdOn;
//    }
//
//    public Date getModifiedOn() {
//        return modifiedOn;
//    }
//
//    public void setModifiedOn(Date modifiedOn) {
//        this.modifiedOn = modifiedOn;
//    }
//
//    public String getNameHindi() {
//        return nameHindi;
//    }
//
//    public void setNameHindi(String nameHindi) {
//        this.nameHindi = nameHindi;
//    }
//}
//
