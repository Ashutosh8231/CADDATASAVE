//package com.cag.datasave.model;
//
//import jakarta.persistence.*;
//import java.util.Date;
//
//@Entity
//@Table(name = "TM_HRMS_DISTRICT", schema = "DEV_EGOV")
//public class District {
//
//    @Id
//    @Column(name = "DIST_ID", nullable = false)
//    private Long id;
//
//    @Column(name = "DIST_CODE", length = 50)
//    private String code;
//
//    @Column(name = "DIST_NAME", length = 50)
//    private String name;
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
//    @Column(name = "CREATEDBY", length = 20)
//    private String createdBy;
//
//    @Column(name = "MODIFIEDBY", length = 20)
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
//}
//
