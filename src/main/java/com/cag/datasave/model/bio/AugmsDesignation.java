package com.cag.datasave.model.bio;

import java.util.Date;

import jakarta.persistence.*;

@Entity
@Table(name = "AUGMS_DESIGNATION", schema = "AUGMENT_DATA")
public class AugmsDesignation {

    @Id
    @Column(name = "DESIGID", length = 100, nullable = false)
    private String desigId;

    @Column(name = "DESIGNAME", length = 255, nullable = false)
    private String desigName;

    @Column(name = "DESIGPARENT", length = 100)
    private String desigParent;

    @Column(name = "COMMENTS", length = 255)
    private String comments;

    @Column(name = "STATEID", length = 100)
    private String stateId;

    @Column(name = "CREATEDBY", length = 100, nullable = false)
    private String createdBy;

    @Column(name = "MODIFIEDBY", length = 100)
    private String modifiedBy;

    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "CREATEDON")
    private Date createdOn;

    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "MODIFIEDON")
    private Date modifiedOn;

    @Temporal(TemporalType.DATE)
    @Column(name = "START_DATE")
    private Date startDate;

    @Temporal(TemporalType.DATE)
    @Column(name = "END_DATE")
    private Date endDate;

    @Column(name = "DESIGNATION_CODE", length = 255)
    private String designationCode;

    @Column(name = "EMPLOYEE_GROUP_ID")
    private Long employeeGroupId;

    @Column(name = "IS_GAZZETED", length = 10)
    private String isGazzeted;

    @Column(name = "PAY_SCALE_ID")
    private Long payScaleId;

    @Column(name = "SELECTION_AUTHORITY_ID")
    private Long selectionAuthorityId;

    @Column(name = "STREAM_ID")
    private Long streamId;

    @Column(name = "DEPUTATION_FLAG", length = 10)
    private String deputationFlag;

    @Column(name = "DESG_LEVEL")
    private Long desgLevel;

    @Column(name = "DESG_IS_ROLE", length = 3)
    private String desgIsRole;

    @Column(name = "DESG_EROLE_ID", length = 20)
    private String desgEroleId;

    @Column(name = "OFFER_OF_APPOINTMENT", length = 255)
    private String offerOfAppointment;

    @Column(name = "DESIG_WFD_TYPE", length = 10)
    private String desigWfdType;

    // ✅ Getters and Setters
    public String getDesigId() {
        return desigId;
    }

    public void setDesigId(String desigId) {
        this.desigId = desigId;
    }

    public String getDesigName() {
        return desigName;
    }

    public void setDesigName(String desigName) {
        this.desigName = desigName;
    }

    public String getDesigParent() {
        return desigParent;
    }

    public void setDesigParent(String desigParent) {
        this.desigParent = desigParent;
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

    public String getDesignationCode() {
        return designationCode;
    }

    public void setDesignationCode(String designationCode) {
        this.designationCode = designationCode;
    }

    public Long getEmployeeGroupId() {
        return employeeGroupId;
    }

    public void setEmployeeGroupId(Long employeeGroupId) {
        this.employeeGroupId = employeeGroupId;
    }

    public String getIsGazzeted() {
        return isGazzeted;
    }

    public void setIsGazzeted(String isGazzeted) {
        this.isGazzeted = isGazzeted;
    }

    public Long getPayScaleId() {
        return payScaleId;
    }

    public void setPayScaleId(Long payScaleId) {
        this.payScaleId = payScaleId;
    }

    public Long getSelectionAuthorityId() {
        return selectionAuthorityId;
    }

    public void setSelectionAuthorityId(Long selectionAuthorityId) {
        this.selectionAuthorityId = selectionAuthorityId;
    }

    public Long getStreamId() {
        return streamId;
    }

    public void setStreamId(Long streamId) {
        this.streamId = streamId;
    }

    public String getDeputationFlag() {
        return deputationFlag;
    }

    public void setDeputationFlag(String deputationFlag) {
        this.deputationFlag = deputationFlag;
    }

    public Long getDesgLevel() {
        return desgLevel;
    }

    public void setDesgLevel(Long desgLevel) {
        this.desgLevel = desgLevel;
    }

    public String getDesgIsRole() {
        return desgIsRole;
    }

    public void setDesgIsRole(String desgIsRole) {
        this.desgIsRole = desgIsRole;
    }

    public String getDesgEroleId() {
        return desgEroleId;
    }

    public void setDesgEroleId(String desgEroleId) {
        this.desgEroleId = desgEroleId;
    }

    public String getOfferOfAppointment() {
        return offerOfAppointment;
    }

    public void setOfferOfAppointment(String offerOfAppointment) {
        this.offerOfAppointment = offerOfAppointment;
    }

    public String getDesigWfdType() {
        return desigWfdType;
    }

    public void setDesigWfdType(String desigWfdType) {
        this.desigWfdType = desigWfdType;
    }
}