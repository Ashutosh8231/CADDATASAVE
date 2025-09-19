//package com.cag.datasave.model;
//
//import jakarta.persistence.Column;
//import jakarta.persistence.Entity;
//import jakarta.persistence.Id;
//import jakarta.persistence.Table;
//
//@Entity
//@Table(name = "TT_HRMS_TRAINING", schema = "DEV_EGOV")
//public class Training {
//
//    @Id
//    @Column(name = "TRN_ROWID", length = 26)
//    private String rowId;
//
//    @Column(name = "TRN_EMPLOYEEID", length = 8)
//    private String employeeId;
//
//    @Column(name = "TRN_EMPLOYEENAME", length = 128)
//    private String employeeName;
//
//    @Column(name = "TRN_COURSEPURPOSE", length = 256)
//    private String coursePurpose;
//
//    @Column(name = "TRN_ORGBY", length = 128)
//    private String organizedBy;
//
//    @Column(name = "TRN_FUNDBY", length = 128)
//    private String fundedBy;
//
//    @Column(name = "TRN_FROMDATE", length = 26)
//    private String fromDate;
//
//    @Column(name = "TRN_TODATE", length = 26)
//    private String toDate;
//
//    @Column(name = "TRN_VENUENAME", length = 1024)
//    private String venueName;
//
//    @Column(name = "TRN_COURSEFEE", length = 8)
//    private String courseFee;
//
//    @Column(name = "TRN_REMARKS", length = 1024)
//    private String remarks;
//
//    @Column(name = "TRN_VENTCHIOCE", length = 26)
//    private String ventChoice;
//
//    @Column(name = "RN", length = 6)
//    private String rn;
//
//    @Column(name = "TRN_CODEMPRETIREDT", length = 26)
//    private String codeEmpRetireDt;
//
//    @Column(name = "TRN_WHENHEADERPICKED", length = 128)
//    private String whenHeaderPicked;
//
//    @Column(name = "STATUS", length = 26)
//    private String status;
//
//
//    public String getRowId() {
//        return rowId;
//    }
//
//    public void setRowId(String rowId) {
//        this.rowId = rowId;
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
//    public String getEmployeeName() {
//        return employeeName;
//    }
//
//    public void setEmployeeName(String employeeName) {
//        this.employeeName = employeeName;
//    }
//
//    public String getCoursePurpose() {
//        return coursePurpose;
//    }
//
//    public void setCoursePurpose(String coursePurpose) {
//        this.coursePurpose = coursePurpose;
//    }
//
//    public String getOrganizedBy() {
//        return organizedBy;
//    }
//
//    public void setOrganizedBy(String organizedBy) {
//        this.organizedBy = organizedBy;
//    }
//
//    public String getFundedBy() {
//        return fundedBy;
//    }
//
//    public void setFundedBy(String fundedBy) {
//        this.fundedBy = fundedBy;
//    }
//
//    public String getFromDate() {
//        return fromDate;
//    }
//
//    public void setFromDate(String fromDate) {
//        this.fromDate = fromDate;
//    }
//
//    public String getToDate() {
//        return toDate;
//    }
//
//    public void setToDate(String toDate) {
//        this.toDate = toDate;
//    }
//
//    public String getVenueName() {
//        return venueName;
//    }
//
//    public void setVenueName(String venueName) {
//        this.venueName = venueName;
//    }
//
//    public String getCourseFee() {
//        return courseFee;
//    }
//
//    public void setCourseFee(String courseFee) {
//        this.courseFee = courseFee;
//    }
//
//    public String getRemarks() {
//        return remarks;
//    }
//
//    public void setRemarks(String remarks) {
//        this.remarks = remarks;
//    }
//
//    public String getVentChoice() {
//        return ventChoice;
//    }
//
//    public void setVentChoice(String ventChoice) {
//        this.ventChoice = ventChoice;
//    }
//
//    public String getRn() {
//        return rn;
//    }
//
//    public void setRn(String rn) {
//        this.rn = rn;
//    }
//
//    public String getCodeEmpRetireDt() {
//        return codeEmpRetireDt;
//    }
//
//    public void setCodeEmpRetireDt(String codeEmpRetireDt) {
//        this.codeEmpRetireDt = codeEmpRetireDt;
//    }
//
//    public String getWhenHeaderPicked() {
//        return whenHeaderPicked;
//    }
//
//    public void setWhenHeaderPicked(String whenHeaderPicked) {
//        this.whenHeaderPicked = whenHeaderPicked;
//    }
//
//    public String getStatus() {
//        return status;
//    }
//
//    public void setStatus(String status) {
//        this.status = status;
//    }
//}