//package com.cag.datasave.model;
//
//import jakarta.persistence.*;
//import java.util.Date;
//
//@Entity
//@Table(name = "TM_HRMS_LANGUAGE", schema = "DEV_EGOV")
//public class Language {
//
//    @Id
//    @Column(name = "LANG_ID")
//    private Long langId;
//
//    @Column(name = "LANG_NAME", length = 50)
//    private String langName;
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
//    @Temporal(TemporalType.TIMESTAMP)
//    @Column(name = "CREATEDON")
//    private Date createdOn;
//
//    @Temporal(TemporalType.TIMESTAMP)
//    @Column(name = "MODIFIEDON")
//    private Date modifiedOn;
//
//    // ---- Getters and Setters ----
//    public Long getLangId() {
//        return langId;
//    }
//
//    public void setLangId(Long langId) {
//        this.langId = langId;
//    }
//
//    public String getLangName() {
//        return langName;
//    }
//
//    public void setLangName(String langName) {
//        this.langName = langName;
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