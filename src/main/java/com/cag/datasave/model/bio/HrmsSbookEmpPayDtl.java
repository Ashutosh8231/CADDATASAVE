package com.cag.datasave.model.bio;


import jakarta.persistence.*;
import java.util.Date;

@Entity
@Table(name = "TL_HRMS_SBOOK_EMP_PAY_DTL_MISSING", schema = "DEV_EGOV")
public class HrmsSbookEmpPayDtl {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "SEPD_ID")
    private Long id;

    @Column(name = "SEPD_EMPLOYEEID", length = 100)
    private String employeeId;

    @Column(name = "SEPD_BASIC")
    private Double basic;

    @Column(name = "SEPD_PAY_SCALE", length = 100)
    private String payScale;

    @Temporal(TemporalType.DATE)
    @Column(name = "SEPD_LAST_INCR_DATE")
    private Date lastIncrementDate;

    @Column(name = "SEPD_OUID", length = 100)
    private String ouid;

    @Column(name = "SEPD_GRADE_AMOUNT")
    private Double gradeAmount;

    @Column(name = "SEPD_IS_PBR_ALLOCATED", length = 4)
    private String isPbrAllocated;

    @Temporal(TemporalType.DATE)
    @Column(name = "SEPD_LAST_PROM_DATE")
    private Date lastPromotionDate;

    @Column(name = "SEPD_IS_NPS", length = 4)
    private String isNps;

    @Column(name = "SEPD_DEPUTATION_FLAG", length = 4)
    private String deputationFlag;

    @Column(name = "SEPD_EMPT_ID")
    private Long emptId;

    @Column(name = "SEPD_PAY_BAND", length = 100)
    private String payBand;

    @Column(name = "SEPD_APPOINTING_AUTHORITY", length = 100)
    private String appointingAuthority;

    @Column(name = "SEPD_CGHS_NUMBER", length = 100)
    private String cghsNumber;

    @Column(name = "SEPD_REPORTING_OFFICER", length = 100)
    private String reportingOfficer;

    @Column(name = "SEPD_ACP_FLAG", length = 4)
    private String acpFlag;

    @Column(name = "SEPD_PF_NUMBER", length = 100)
    private String pfNumber;

    @Column(name = "SEPD_PAY_LEVEL")
    private Integer payLevel;

    @Temporal(TemporalType.DATE)
    @Column(name = "SEPD_FROM_DATE")
    private Date fromDate;

    @Column(name = "SEPD_GRADE_PAY")
    private Double gradePay;

    @Temporal(TemporalType.DATE)
    @Column(name = "SEPD_TO_DATE")
    private Date toDate;

    @Column(name = "SEPD_PFMS_CODE", length = 100)
    private String pfmsCode;

    @Column(name = "SEPD_ORDER_NO", length = 100)
    private String orderNo;

    @Column(name = "SEPD_REASON", length = 100)
    private String reason;

    @Column(name = "WFOID", length = 50)
    private String wfoid;

    @Column(name = "REPORTING_OFFICER", length = 255)
    private String reportingOfficerName;

    // Getters and Setters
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

    public Double getBasic() {
        return basic;
    }

    public void setBasic(Double basic) {
        this.basic = basic;
    }

    public String getPayScale() {
        return payScale;
    }

    public void setPayScale(String payScale) {
        this.payScale = payScale;
    }

    public Date getLastIncrementDate() {
        return lastIncrementDate;
    }

    public void setLastIncrementDate(Date lastIncrementDate) {
        this.lastIncrementDate = lastIncrementDate;
    }

    public String getOuid() {
        return ouid;
    }

    public void setOuid(String ouid) {
        this.ouid = ouid;
    }

    public Double getGradeAmount() {
        return gradeAmount;
    }

    public void setGradeAmount(Double gradeAmount) {
        this.gradeAmount = gradeAmount;
    }

    public String getIsPbrAllocated() {
        return isPbrAllocated;
    }

    public void setIsPbrAllocated(String isPbrAllocated) {
        this.isPbrAllocated = isPbrAllocated;
    }

    public Date getLastPromotionDate() {
        return lastPromotionDate;
    }

    public void setLastPromotionDate(Date lastPromotionDate) {
        this.lastPromotionDate = lastPromotionDate;
    }

    public String getIsNps() {
        return isNps;
    }

    public void setIsNps(String isNps) {
        this.isNps = isNps;
    }

    public String getDeputationFlag() {
        return deputationFlag;
    }

    public void setDeputationFlag(String deputationFlag) {
        this.deputationFlag = deputationFlag;
    }

    public Long getEmptId() {
        return emptId;
    }

    public void setEmptId(Long emptId) {
        this.emptId = emptId;
    }

    public String getPayBand() {
        return payBand;
    }

    public void setPayBand(String payBand) {
        this.payBand = payBand;
    }

    public String getAppointingAuthority() {
        return appointingAuthority;
    }

    public void setAppointingAuthority(String appointingAuthority) {
        this.appointingAuthority = appointingAuthority;
    }

    public String getCghsNumber() {
        return cghsNumber;
    }

    public void setCghsNumber(String cghsNumber) {
        this.cghsNumber = cghsNumber;
    }

    public String getReportingOfficer() {
        return reportingOfficer;
    }

    public void setReportingOfficer(String reportingOfficer) {
        this.reportingOfficer = reportingOfficer;
    }

    public String getAcpFlag() {
        return acpFlag;
    }

    public void setAcpFlag(String acpFlag) {
        this.acpFlag = acpFlag;
    }

    public String getPfNumber() {
        return pfNumber;
    }

    public void setPfNumber(String pfNumber) {
        this.pfNumber = pfNumber;
    }

    public Integer getPayLevel() {
        return payLevel;
    }

    public void setPayLevel(Integer payLevel) {
        this.payLevel = payLevel;
    }

    public Date getFromDate() {
        return fromDate;
    }

    public void setFromDate(Date fromDate) {
        this.fromDate = fromDate;
    }

    public Double getGradePay() {
        return gradePay;
    }

    public void setGradePay(Double gradePay) {
        this.gradePay = gradePay;
    }

    public Date getToDate() {
        return toDate;
    }

    public void setToDate(Date toDate) {
        this.toDate = toDate;
    }

    public String getPfmsCode() {
        return pfmsCode;
    }

    public void setPfmsCode(String pfmsCode) {
        this.pfmsCode = pfmsCode;
    }

    public String getOrderNo() {
        return orderNo;
    }

    public void setOrderNo(String orderNo) {
        this.orderNo = orderNo;
    }

    public String getReason() {
        return reason;
    }

    public void setReason(String reason) {
        this.reason = reason;
    }

    public String getWfoid() {
        return wfoid;
    }

    public void setWfoid(String wfoid) {
        this.wfoid = wfoid;
    }

    public String getReportingOfficerName() {
        return reportingOfficerName;
    }

    public void setReportingOfficerName(String reportingOfficerName) {
        this.reportingOfficerName = reportingOfficerName;
    }
}
