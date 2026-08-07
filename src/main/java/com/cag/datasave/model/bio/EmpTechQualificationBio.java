package com.cag.datasave.model.bio;


import jakarta.persistence.*;
import java.util.Date;

@Entity
@Table(name = "TL_HRMS_SBOOK_EMP_TECH_QLF_MISSING", schema = "DEV_EGOV_DATA")
public class EmpTechQualificationBio {

    @Id
    @Column(name = "SETQ_ID", nullable = false)
    private Long id;

    @Column(name = "SETQ_EMPLOYEEID", length = 100)
    private String employeeId;

    @Column(name = "SETQ_IS_BEFORE_JOINING", length = 4)
    private String isBeforeJoining;

    @Column(name = "SETQ_TRAINING_TYPE_ID")
    private Long trainingTypeId;

    @Column(name = "SETQ_INSTITUTE_NAME", length = 300)
    private String instituteName;

    @Column(name = "SETQ_SPECIALIZATION_ID")
    private Long specializationId;

    @Column(name = "SETQ_SUBSPECIALIZATION", length = 100)
    private String subSpecialization;

    @Column(name = "SETQ_QUALIFYING_YEAR")
    private Integer qualifyingYear;

    @Column(name = "SETQ_MARKS_OBTAINED", length = 100)
    private String marksObtained;

    @Column(name = "SETQ_ATCH_CAPTION", length = 100)
    private String attachmentCaption;

    @Column(name = "SETQ_ATCH_URL", length = 100)
    private String attachmentUrl;

    @Temporal(TemporalType.DATE)
    @Column(name = "SETQ_FRM_DATE")
    private Date fromDate;

    @Temporal(TemporalType.DATE)
    @Column(name = "SETQ_TO_DATE")
    private Date toDate;

    @Column(name = "SETQ_CAPACITY", length = 100)
    private String capacity;

    @Column(name = "WFOID", length = 100)
    private String wfoId;



    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getEmployeeId() {
        return employeeId;
    }

    public void setEmployeeId(String employeeId) {
        this.employeeId = employeeId;
    }

    public String getIsBeforeJoining() {
        return isBeforeJoining;
    }

    public void setIsBeforeJoining(String isBeforeJoining) {
        this.isBeforeJoining = isBeforeJoining;
    }

    public Long getTrainingTypeId() {
        return trainingTypeId;
    }

    public void setTrainingTypeId(Long trainingTypeId) {
        this.trainingTypeId = trainingTypeId;
    }

    public String getInstituteName() {
        return instituteName;
    }

    public void setInstituteName(String instituteName) {
        this.instituteName = instituteName;
    }

    public Long getSpecializationId() {
        return specializationId;
    }

    public void setSpecializationId(Long specializationId) {
        this.specializationId = specializationId;
    }

    public String getSubSpecialization() {
        return subSpecialization;
    }

    public void setSubSpecialization(String subSpecialization) {
        this.subSpecialization = subSpecialization;
    }

    public Integer getQualifyingYear() {
        return qualifyingYear;
    }

    public void setQualifyingYear(Integer qualifyingYear) {
        this.qualifyingYear = qualifyingYear;
    }

    public String getMarksObtained() {
        return marksObtained;
    }

    public void setMarksObtained(String marksObtained) {
        this.marksObtained = marksObtained;
    }

    public String getAttachmentCaption() {
        return attachmentCaption;
    }

    public void setAttachmentCaption(String attachmentCaption) {
        this.attachmentCaption = attachmentCaption;
    }

    public String getAttachmentUrl() {
        return attachmentUrl;
    }

    public void setAttachmentUrl(String attachmentUrl) {
        this.attachmentUrl = attachmentUrl;
    }

    public Date getFromDate() {
        return fromDate;
    }

    public void setFromDate(Date fromDate) {
        this.fromDate = fromDate;
    }

    public Date getToDate() {
        return toDate;
    }

    public void setToDate(Date toDate) {
        this.toDate = toDate;
    }

    public String getCapacity() {
        return capacity;
    }

    public void setCapacity(String capacity) {
        this.capacity = capacity;
    }

    public String getWfoId() {
        return wfoId;
    }

    public void setWfoId(String wfoId) {
        this.wfoId = wfoId;
    }
}