package com.cag.datasave.model.bio;

import java.math.BigDecimal;
import java.util.Date;

import jakarta.persistence.*;

@Entity
@Table(name = "Beams_exp_Refunds_2627_PROD", schema = "DEV_EGOV_DATA")
public class BeamsExpRefunds {

    @Id
    @Column(name = "ID")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "finyear")
    private String finyear;

    @Column(name = "grant_no")
    private String grantNo;

    @Column(name = "majorhd_code")
    private String majorhdCode;

    @Column(name = "submajorhd_code")
    private String submajorhdCode;

    @Column(name = "minorhd_code")
    private String minorhdCode;

    @Column(name = "subhd_code")
    private String subhdCode;

    @Column(name = "detailhd_code")
    private String detailhdCode;

    @Column(name = "ddo_code")
    private String ddoCode;

    @Column(name = "group_id")
    private String groupId;

    @Column(name = "obj_code")
    private String objCode;

    @Column(name = "subobj_code")
    private String subobjCode;

    @Column(name = "sub_subobj_code")
    private String subSubobjCode;

    @Column(name = "refund_I")
    private BigDecimal refundI;

    @Column(name = "remark_I")
    private String remarkI;

    @Column(name = "refund_A")
    private BigDecimal refundA;

    @Column(name = "remark_A")
    private String remarkA;

    @Column(name = "refund_F")
    private BigDecimal refundF;

    @Column(name = "remark_F")
    private String remarkF;

    @Column(name = "flag_A")
    private String flagA;

    @Column(name = "flag_F")
    private String flagF;

    @Column(name = "exp_created_id")
    private Integer expCreatedId;

    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "final_date")
    private Date finalDate;

    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "update_date")
    private Date updateDate;

    @Column(name = "update_by")
    private String updateBy;

    @Column(name = "Ac_head")
    private String acHead;

    @Column(name = "budget_cat")
    private String budgetCat;

    @Column(name = "parent_ddo_code")
    private BigDecimal parentDdoCode;

    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "challan_date")
    private Date challanDate;

    @Column(name = "challan_number")
    private String challanNumber;

    @Column(name = "beneficial")
    private String beneficial;

    @Column(name = "bank_name")
    private String bankName;

    @Column(name = "IFSC_CODE")
    private String ifscCode;

    @Column(name = "DDCHEQ_IFSCCODE")
    private String ddcheqIfscCode;

    @Column(name = "Payment_mode")
    private String paymentMode;

    @Column(name = "Challan_for")
    private String challanFor;

    @Column(name = "Challan_source")
    private String challanSource;

    @Column(name = "Bill_no")
    private String billNo;

    @Column(name = "cheque_no")
    private String chequeNo;

    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "cheque_date")
    private Date chequeDate;

    @Column(name = "instrument_finyear")
    private String instrumentFinyear;

    @Column(name = "refund_C")
    private BigDecimal refundC;

    @Column(name = "remark_C")
    private String remarkC;

    // ---------------- Getters and Setters ----------------

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getFinyear() {
        return finyear;
    }

    public void setFinyear(String finyear) {
        this.finyear = finyear;
    }

    public String getGrantNo() {
        return grantNo;
    }

    public void setGrantNo(String grantNo) {
        this.grantNo = grantNo;
    }

    public String getMajorhdCode() {
        return majorhdCode;
    }

    public void setMajorhdCode(String majorhdCode) {
        this.majorhdCode = majorhdCode;
    }

    public String getSubmajorhdCode() {
        return submajorhdCode;
    }

    public void setSubmajorhdCode(String submajorhdCode) {
        this.submajorhdCode = submajorhdCode;
    }

    public String getMinorhdCode() {
        return minorhdCode;
    }

    public void setMinorhdCode(String minorhdCode) {
        this.minorhdCode = minorhdCode;
    }

    public String getSubhdCode() {
        return subhdCode;
    }

    public void setSubhdCode(String subhdCode) {
        this.subhdCode = subhdCode;
    }

    public String getDetailhdCode() {
        return detailhdCode;
    }

    public void setDetailhdCode(String detailhdCode) {
        this.detailhdCode = detailhdCode;
    }

    public String getDdoCode() {
        return ddoCode;
    }

    public void setDdoCode(String ddoCode) {
        this.ddoCode = ddoCode;
    }

    public String getGroupId() {
        return groupId;
    }

    public void setGroupId(String groupId) {
        this.groupId = groupId;
    }

    public String getObjCode() {
        return objCode;
    }

    public void setObjCode(String objCode) {
        this.objCode = objCode;
    }

    public String getSubobjCode() {
        return subobjCode;
    }

    public void setSubobjCode(String subobjCode) {
        this.subobjCode = subobjCode;
    }

    public String getSubSubobjCode() {
        return subSubobjCode;
    }

    public void setSubSubobjCode(String subSubobjCode) {
        this.subSubobjCode = subSubobjCode;
    }

    public BigDecimal getRefundI() {
        return refundI;
    }

    public void setRefundI(BigDecimal refundI) {
        this.refundI = refundI;
    }

    public String getRemarkI() {
        return remarkI;
    }

    public void setRemarkI(String remarkI) {
        this.remarkI = remarkI;
    }

    public BigDecimal getRefundA() {
        return refundA;
    }

    public void setRefundA(BigDecimal refundA) {
        this.refundA = refundA;
    }

    public String getRemarkA() {
        return remarkA;
    }

    public void setRemarkA(String remarkA) {
        this.remarkA = remarkA;
    }

    public BigDecimal getRefundF() {
        return refundF;
    }

    public void setRefundF(BigDecimal refundF) {
        this.refundF = refundF;
    }

    public String getRemarkF() {
        return remarkF;
    }

    public void setRemarkF(String remarkF) {
        this.remarkF = remarkF;
    }

    public String getFlagA() {
        return flagA;
    }

    public void setFlagA(String flagA) {
        this.flagA = flagA;
    }

    public String getFlagF() {
        return flagF;
    }

    public void setFlagF(String flagF) {
        this.flagF = flagF;
    }

    public Integer getExpCreatedId() {
        return expCreatedId;
    }

    public void setExpCreatedId(Integer expCreatedId) {
        this.expCreatedId = expCreatedId;
    }

    public Date getFinalDate() {
        return finalDate;
    }

    public void setFinalDate(Date finalDate) {
        this.finalDate = finalDate;
    }

    public Date getUpdateDate() {
        return updateDate;
    }

    public void setUpdateDate(Date updateDate) {
        this.updateDate = updateDate;
    }

    public String getUpdateBy() {
        return updateBy;
    }

    public void setUpdateBy(String updateBy) {
        this.updateBy = updateBy;
    }

    public String getAcHead() {
        return acHead;
    }

    public void setAcHead(String acHead) {
        this.acHead = acHead;
    }

    public String getBudgetCat() {
        return budgetCat;
    }

    public void setBudgetCat(String budgetCat) {
        this.budgetCat = budgetCat;
    }

    public BigDecimal getParentDdoCode() {
        return parentDdoCode;
    }

    public void setParentDdoCode(BigDecimal parentDdoCode) {
        this.parentDdoCode = parentDdoCode;
    }

    public Date getChallanDate() {
        return challanDate;
    }

    public void setChallanDate(Date challanDate) {
        this.challanDate = challanDate;
    }

    public String getChallanNumber() {
        return challanNumber;
    }

    public void setChallanNumber(String challanNumber) {
        this.challanNumber = challanNumber;
    }

    public String getBeneficial() {
        return beneficial;
    }

    public void setBeneficial(String beneficial) {
        this.beneficial = beneficial;
    }

    public String getBankName() {
        return bankName;
    }

    public void setBankName(String bankName) {
        this.bankName = bankName;
    }

    public String getIfscCode() {
        return ifscCode;
    }

    public void setIfscCode(String ifscCode) {
        this.ifscCode = ifscCode;
    }

    public String getDdcheqIfscCode() {
        return ddcheqIfscCode;
    }

    public void setDdcheqIfscCode(String ddcheqIfscCode) {
        this.ddcheqIfscCode = ddcheqIfscCode;
    }

    public String getPaymentMode() {
        return paymentMode;
    }

    public void setPaymentMode(String paymentMode) {
        this.paymentMode = paymentMode;
    }

    public String getChallanFor() {
        return challanFor;
    }

    public void setChallanFor(String challanFor) {
        this.challanFor = challanFor;
    }

    public String getChallanSource() {
        return challanSource;
    }

    public void setChallanSource(String challanSource) {
        this.challanSource = challanSource;
    }

    public String getBillNo() {
        return billNo;
    }

    public void setBillNo(String billNo) {
        this.billNo = billNo;
    }

    public String getChequeNo() {
        return chequeNo;
    }

    public void setChequeNo(String chequeNo) {
        this.chequeNo = chequeNo;
    }

    public Date getChequeDate() {
        return chequeDate;
    }

    public void setChequeDate(Date chequeDate) {
        this.chequeDate = chequeDate;
    }

    public String getInstrumentFinyear() {
        return instrumentFinyear;
    }

    public void setInstrumentFinyear(String instrumentFinyear) {
        this.instrumentFinyear = instrumentFinyear;
    }

    public BigDecimal getRefundC() {
        return refundC;
    }

    public void setRefundC(BigDecimal refundC) {
        this.refundC = refundC;
    }

    public String getRemarkC() {
        return remarkC;
    }

    public void setRemarkC(String remarkC) {
        this.remarkC = remarkC;
    }
}