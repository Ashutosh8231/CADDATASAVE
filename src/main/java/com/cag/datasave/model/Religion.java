//package com.cag.datasave.model;
//
//import jakarta.persistence.*;
//import java.util.Date;
//
//@Entity
//@Table(name = "TM_HRMS_RELIGION", schema = "DEV_EGOV")
//public class Religion {
//
//    @Id
//    @Column(name = "RLGN_ID")
//    private Long id;
//
//    @Column(name = "RLGN_NAME", length = 50, nullable = false)
//    private String name;
//
//    @Column(name = "START_DATE")
//    @Temporal(TemporalType.DATE)
//    private Date startDate;
//
//    @Column(name = "END_DATE")
//    @Temporal(TemporalType.DATE)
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
//    @Column(name = "CREATEDON")
//    @Temporal(TemporalType.TIMESTAMP)
//    private Date createdOn;
//
//    @Column(name = "MODIFIEDON")
//    @Temporal(TemporalType.TIMESTAMP)
//    private Date modifiedOn;
//
//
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
//}
