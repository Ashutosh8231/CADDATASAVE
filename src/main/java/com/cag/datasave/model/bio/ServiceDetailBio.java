package com.cag.datasave.model.bio;


import jakarta.persistence.*;
import java.util.Date;

@Entity
@Table(name = "TL_HRMS_SERVICE_DETAIL", schema = "DEV_EGOV_DATA")
public class ServiceDetailBio {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) 
    @Column(name = "SERVICE_DETAIL_ID")
    private Long serviceDetailId;

    @Column(name = "EMPLOYEEID", length = 100)
    private String employeeId;

    @Column(name = "BATCH")
    private Integer batch;

    @Column(name = "CADRE", length = 100)
    private String cadre;

    @Column(name = "SERVICE_ID")
    private Long serviceId;

    @Column(name = "PAY_EVENT", length = 100)
    private String payEvent;

    @Column(name = "BASIC_PAY")
    private Double basicPay;

    @Column(name = "DESIGNATION_ID")
    private Long designationId;

    @Column(name = "PAY_MATRIX_LEVEL", length = 50)
    private String payMatrixLevel;

    @Temporal(TemporalType.DATE)
    @Column(name = "PAY_EFFECTIVE_DATE")
    private Date payEffectiveDate;

    @Column(name = "MIN_DEPT_OFFICE_ID")
    private Long minDeptOfficeId;

    @Column(name = "WHETHER_ON_DEPUTATION")
    private Integer whetherOnDeputation; // NUMBER(1) → use Integer/Boolean

    @Column(name = "CURRENT_NODAL_OFFICER_WISE")
    private Long currentNodalOfficerWise;

    // ---- Audit Columns ----
    @Temporal(TemporalType.DATE)
    @Column(name = "START_DATE")
    private Date startDate;

    @Temporal(TemporalType.DATE)
    @Column(name = "END_DATE")
    private Date endDate;

    @Column(name = "STATEID", length = 50)
    private String stateId;

    @Column(name = "CREATEDBY", length = 100)
    private String createdBy;

    @Column(name = "MODIFIEDBY", length = 100)
    private String modifiedBy;

    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "CREATEDON")
    private Date createdOn;

    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "MODIFIEDON")
    private Date modifiedOn;

    // -------- Getters & Setters --------

    public Long getServiceDetailId() {
        return serviceDetailId;
    }

    public void setServiceDetailId(Long serviceDetailId) {
        this.serviceDetailId = serviceDetailId;
    }

    public String getEmployeeId() {
        return employeeId;
    }

    public void setEmployeeId(String employeeId) {
        this.employeeId = employeeId;
    }

    public Integer getBatch() {
        return batch;
    }

    public void setBatch(Integer batch) {
        this.batch = batch;
    }

    public String getCadre() {
        return cadre;
    }

    public void setCadre(String cadre) {
        this.cadre = cadre;
    }

    public Long getServiceId() {
        return serviceId;
    }

    public void setServiceId(Long serviceId) {
        this.serviceId = serviceId;
    }

    public String getPayEvent() {
        return payEvent;
    }

    public void setPayEvent(String payEvent) {
        this.payEvent = payEvent;
    }

    public Double getBasicPay() {
        return basicPay;
    }

    public void setBasicPay(Double basicPay) {
        this.basicPay = basicPay;
    }

    public Long getDesignationId() {
        return designationId;
    }

    public void setDesignationId(Long designationId) {
        this.designationId = designationId;
    }

    public String getPayMatrixLevel() {
        return payMatrixLevel;
    }

    public void setPayMatrixLevel(String payMatrixLevel) {
        this.payMatrixLevel = payMatrixLevel;
    }

    public Date getPayEffectiveDate() {
        return payEffectiveDate;
    }

    public void setPayEffectiveDate(Date payEffectiveDate) {
        this.payEffectiveDate = payEffectiveDate;
    }

    public Long getMinDeptOfficeId() {
        return minDeptOfficeId;
    }

    public void setMinDeptOfficeId(Long minDeptOfficeId) {
        this.minDeptOfficeId = minDeptOfficeId;
    }

    public Integer getWhetherOnDeputation() {
        return whetherOnDeputation;
    }

    public void setWhetherOnDeputation(Integer whetherOnDeputation) {
        this.whetherOnDeputation = whetherOnDeputation;
    }

    public Long getCurrentNodalOfficerWise() {
        return currentNodalOfficerWise;
    }

    public void setCurrentNodalOfficerWise(Long currentNodalOfficerWise) {
        this.currentNodalOfficerWise = currentNodalOfficerWise;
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
}