package com.cag.datasave.model.bio;

import jakarta.persistence.*;
import java.util.Date;

@Entity
@Table(name = "TM_CLAIM_MEDICAL_HOSPITAL", schema = "DEV_EGOV_DATA")
public class ClaimMedicalHospital {

    @Id
    @Column(name = "HOSPITAL_ID")
    private Long hospitalId;

    @Column(name = "HOSPITAL_CODE", nullable = false, length = 500)
    private String hospitalCode;

    @Column(name = "HOSPITAL_NAME", nullable = false, length = 500)
    private String hospitalName;

    @Column(name = "HOSPITAL_ADDRESS", nullable = false, length = 500)
    private String hospitalAddress;

    @Column(name = "STATEID", nullable = false, length = 50)
    private String stateId;

    @Column(name = "CREATEDBY", nullable = false, length = 50)
    private String createdBy;

    @Column(name = "CREATEDON", nullable = false)
    @Temporal(TemporalType.TIMESTAMP)
    private Date createdOn;

    @Column(name = "MODIFIEDBY", length = 50)
    private String modifiedBy;

    @Column(name = "MODIFIEDON")
    @Temporal(TemporalType.TIMESTAMP)
    private Date modifiedOn;

    @Column(name = "ACCREDITATION", length = 500)
    private String accreditation;

    @Column(name = "TIER_TYPE", length = 500)
    private String tierType;

    @Column(name = "FACILITIES", length = 500)
    private String facilities;

    @Column(name = "CMPA_STATE_ID")
    private Long cmpaStateId;

    @Column(name = "CMPA_CITY_ID")
    private Long cmpaCityId;

    // 🔹 Constructors
    public ClaimMedicalHospital() {}

    // 🔹 Getters & Setters

    public Long getHospitalId() {
        return hospitalId;
    }

    public void setHospitalId(Long hospitalId) {
        this.hospitalId = hospitalId;
    }

    public String getHospitalCode() {
        return hospitalCode;
    }

    public void setHospitalCode(String hospitalCode) {
        this.hospitalCode = hospitalCode;
    }

    public String getHospitalName() {
        return hospitalName;
    }

    public void setHospitalName(String hospitalName) {
        this.hospitalName = hospitalName;
    }

    public String getHospitalAddress() {
        return hospitalAddress;
    }

    public void setHospitalAddress(String hospitalAddress) {
        this.hospitalAddress = hospitalAddress;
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

    public Date getCreatedOn() {
        return createdOn;
    }

    public void setCreatedOn(Date createdOn) {
        this.createdOn = createdOn;
    }

    public String getModifiedBy() {
        return modifiedBy;
    }

    public void setModifiedBy(String modifiedBy) {
        this.modifiedBy = modifiedBy;
    }

    public Date getModifiedOn() {
        return modifiedOn;
    }

    public void setModifiedOn(Date modifiedOn) {
        this.modifiedOn = modifiedOn;
    }

    public String getAccreditation() {
        return accreditation;
    }

    public void setAccreditation(String accreditation) {
        this.accreditation = accreditation;
    }

    public String getTierType() {
        return tierType;
    }

    public void setTierType(String tierType) {
        this.tierType = tierType;
    }

    public String getFacilities() {
        return facilities;
    }

    public void setFacilities(String facilities) {
        this.facilities = facilities;
    }

    public Long getCmpaStateId() {
        return cmpaStateId;
    }

    public void setCmpaStateId(Long cmpaStateId) {
        this.cmpaStateId = cmpaStateId;
    }

    public Long getCmpaCityId() {
        return cmpaCityId;
    }

    public void setCmpaCityId(Long cmpaCityId) {
        this.cmpaCityId = cmpaCityId;
    }
}