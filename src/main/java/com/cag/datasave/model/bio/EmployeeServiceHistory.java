package com.cag.datasave.model.bio;

import jakarta.persistence.*;
import java.util.Date;

@Entity
@Table(name = "TL_HRMS_SBOOK_EMP_SRVC_HISTORY_3300", schema = "DEV_EGOV_DATA")
public class EmployeeServiceHistory {

    @Id
    @Column(name = "SESH_ID", nullable = false)
    private Long id;

    @Column(name = "SESH_OFC_ORD_NO", length = 100)
    private String officeOrderNo;

    @Temporal(TemporalType.DATE)
    @Column(name = "SESH_OFC_ORD_DATE")
    private Date officeOrderDate;

    @Column(name = "SESH_POSTING_SRC_ID")
    private Long postingSourceId;

    @Column(name = "ESH_EMPLOYEEID", length = 100)
    private String employeeId;

    @Column(name = "SESH_FRM_ORG_UNIT_ID", length = 100)
    private String fromOrgUnitId;

    @Column(name = "SESH_TO_ORG_UNIT_ID", length = 100)
    private String toOrgUnitId;

    @Column(name = "SESH_OLD_DESIG_ID", length = 100)
    private String oldDesignationId;

    @Column(name = "SESH_NEW_DESIG_ID", length = 100)
    private String newDesignationId;

    @Column(name = "SESH_OUID_OFC", length = 100)
    private String ouidOffice;

    @Column(name = "SESH_EMPLOYEEID_RO", length = 100)
    private String employeeIdRo;

    @Temporal(TemporalType.DATE)
    @Column(name = "SESH_JOINING_DATE")
    private Date joiningDate;

    @Column(name = "SESH_IS_REP_OFCR", length = 10)
    private String isRepOfficer;

    @Temporal(TemporalType.DATE)
    @Column(name = "SESH_RELIEVING_DATE")
    private Date relievingDate;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getOfficeOrderNo() {
        return officeOrderNo;
    }

    public void setOfficeOrderNo(String officeOrderNo) {
        this.officeOrderNo = officeOrderNo;
    }

    public Date getOfficeOrderDate() {
        return officeOrderDate;
    }

    public void setOfficeOrderDate(Date officeOrderDate) {
        this.officeOrderDate = officeOrderDate;
    }

    public Long getPostingSourceId() {
        return postingSourceId;
    }

    public void setPostingSourceId(Long postingSourceId) {
        this.postingSourceId = postingSourceId;
    }

    public String getEmployeeId() {
        return employeeId;
    }

    public void setEmployeeId(String employeeId) {
        this.employeeId = employeeId;
    }

    public String getFromOrgUnitId() {
        return fromOrgUnitId;
    }

    public void setFromOrgUnitId(String fromOrgUnitId) {
        this.fromOrgUnitId = fromOrgUnitId;
    }

    public String getToOrgUnitId() {
        return toOrgUnitId;
    }

    public void setToOrgUnitId(String toOrgUnitId) {
        this.toOrgUnitId = toOrgUnitId;
    }

    public String getOldDesignationId() {
        return oldDesignationId;
    }

    public void setOldDesignationId(String oldDesignationId) {
        this.oldDesignationId = oldDesignationId;
    }

    public String getNewDesignationId() {
        return newDesignationId;
    }

    public void setNewDesignationId(String newDesignationId) {
        this.newDesignationId = newDesignationId;
    }

    public String getOuidOffice() {
        return ouidOffice;
    }

    public void setOuidOffice(String ouidOffice) {
        this.ouidOffice = ouidOffice;
    }

    public String getEmployeeIdRo() {
        return employeeIdRo;
    }

    public void setEmployeeIdRo(String employeeIdRo) {
        this.employeeIdRo = employeeIdRo;
    }

    public Date getJoiningDate() {
        return joiningDate;
    }

    public void setJoiningDate(Date joiningDate) {
        this.joiningDate = joiningDate;
    }

    public String getIsRepOfficer() {
        return isRepOfficer;
    }

    public void setIsRepOfficer(String isRepOfficer) {
        this.isRepOfficer = isRepOfficer;
    }

    public Date getRelievingDate() {
        return relievingDate;
    }

    public void setRelievingDate(Date relievingDate) {
        this.relievingDate = relievingDate;
    }
}