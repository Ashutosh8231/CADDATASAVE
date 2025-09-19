//package com.cag.datasave.model;
//
//import jakarta.persistence.Column;
//import jakarta.persistence.Entity;
//import jakarta.persistence.Id;
//import jakarta.persistence.Table;
//import java.util.Date;
//
//@Entity
//@Table(name = "TL_HRMS_SBOOK_EMP_PREV_SRV", schema = "DEV_EGOV")
//public class PrevService {
//
//    @Id
//    @Column(name = "SEPS_ID", nullable = false)
//    private Long id;
//
//    @Column(name = "SEPS_EMPLOYEEID", length = 100)
//    private String employeeId;
//
//    @Column(name = "SEPS_FROM_DATE")
//    private Date fromDate;
//
//    @Column(name = "SEPS_TO_DATE")
//    private Date toDate;
//
//    @Column(name = "SEPS_POST_HELD", length = 100)
//    private String postHeld;
//
//    @Column(name = "SEPS_QUALIFICATION", length = 100)
//    private String qualification;
//
//    @Column(name = "SEPS_ORG_NAME", length = 100)
//    private String orgName;
//
//    @Column(name = "SEPS_ORGT_ID", length = 100)
//    private String orgtId;
//
//    @Column(name = "SEPS_IS_QLF_SRVC", length = 4)
//    private String isQlfService;
//
//    @Column(name = "SEPS_IS_FOREIGN_SRVC", length = 4)
//    private String isForeignService;
//
//    @Column(name = "SEPS_IS_PAST_EXP", length = 4)
//    private String isPastExp;
//
//    @Column(name = "SEPS_LOCATION", length = 100)
//    private String location;
//
//    @Column(name = "SEPS_WORK_EXP", length = 100)
//    private String workExp;
//
//    @Column(name = "SEPS_WORK_DESC", length = 100)
//    private String workDesc;
//
//    @Column(name = "SEPS_DESIGNATION", length = 100)
//    private String designation;
//
//    @Column(name = "SEPS_BASIC_PAY", length = 100)
//    private String basicPay;
//
//    @Column(name = "SEPS_GRADE", length = 100)
//    private String grade;
//
//    @Column(name = "SEPS_SKILL", length = 100)
//    private String skill;
//
//    @Column(name = "SEPS_REMARK", length = 250)
//    private String remark;
//
//    @Column(name = "SEPS_BEFORE_JOIN")
//    private Integer beforeJoin;
//
//    // ---------------- Getters and Setters ----------------
//
//    public Long getId() {
//        return id;
//    }
//
//    public void setId(Long id) {
//        this.id = id;
//    }
//
//    public String getEmployeeId() {
//        return employeeId;
//    }
//
//    public void setEmployeeId(String employeeId) {
//        this.employeeId = employeeId;
//    }
//
//    public Date getFromDate() {
//        return fromDate;
//    }
//
//    public void setFromDate(Date fromDate) {
//        this.fromDate = fromDate;
//    }
//
//    public Date getToDate() {
//        return toDate;
//    }
//
//    public void setToDate(Date toDate) {
//        this.toDate = toDate;
//    }
//
//    public String getPostHeld() {
//        return postHeld;
//    }
//
//    public void setPostHeld(String postHeld) {
//        this.postHeld = postHeld;
//    }
//
//    public String getQualification() {
//        return qualification;
//    }
//
//    public void setQualification(String qualification) {
//        this.qualification = qualification;
//    }
//
//    public String getOrgName() {
//        return orgName;
//    }
//
//    public void setOrgName(String orgName) {
//        this.orgName = orgName;
//    }
//
//    public String getOrgtId() {
//        return orgtId;
//    }
//
//    public void setOrgtId(String orgtId) {
//        this.orgtId = orgtId;
//    }
//
//    public String getIsQlfService() {
//        return isQlfService;
//    }
//
//    public void setIsQlfService(String isQlfService) {
//        this.isQlfService = isQlfService;
//    }
//
//    public String getIsForeignService() {
//        return isForeignService;
//    }
//
//    public void setIsForeignService(String isForeignService) {
//        this.isForeignService = isForeignService;
//    }
//
//    public String getIsPastExp() {
//        return isPastExp;
//    }
//
//    public void setIsPastExp(String isPastExp) {
//        this.isPastExp = isPastExp;
//    }
//
//    public String getLocation() {
//        return location;
//    }
//
//    public void setLocation(String location) {
//        this.location = location;
//    }
//
//    public String getWorkExp() {
//        return workExp;
//    }
//
//    public void setWorkExp(String workExp) {
//        this.workExp = workExp;
//    }
//
//    public String getWorkDesc() {
//        return workDesc;
//    }
//
//    public void setWorkDesc(String workDesc) {
//        this.workDesc = workDesc;
//    }
//
//    public String getDesignation() {
//        return designation;
//    }
//
//    public void setDesignation(String designation) {
//        this.designation = designation;
//    }
//
//    public String getBasicPay() {
//        return basicPay;
//    }
//
//    public void setBasicPay(String basicPay) {
//        this.basicPay = basicPay;
//    }
//
//    public String getGrade() {
//        return grade;
//    }
//
//    public void setGrade(String grade) {
//        this.grade = grade;
//    }
//
//    public String getSkill() {
//        return skill;
//    }
//
//    public void setSkill(String skill) {
//        this.skill = skill;
//    }
//
//    public String getRemark() {
//        return remark;
//    }
//
//    public void setRemark(String remark) {
//        this.remark = remark;
//    }
//
//    public Integer getBeforeJoin() {
//        return beforeJoin;
//    }
//
//    public void setBeforeJoin(Integer beforeJoin) {
//        this.beforeJoin = beforeJoin;
//    }
//}
