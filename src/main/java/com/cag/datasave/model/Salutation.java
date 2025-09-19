//package com.cag.datasave.model;
//
//import jakarta.persistence.*;
//import java.util.Date;
//
//@Entity
//@Table(name = "TM_HRMS_SALUTATION", schema = "DEV_EGOV")
//public class Salutation {
//
//    @Id
//    @Column(name = "SALU_ID", nullable = false)
//    private Long id;
//
//    @Column(name = "SALU_NAME", length = 100)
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
//    @Column(name = "SALU_TYPE", length = 3)
//    private String type;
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
//
//    public String getType() {
//        return type;
//    }
//
//    public void setType(String type) {
//        this.type = type;
//    }
//}
