package com.cag.datasave.model.bio;

import java.math.BigDecimal;

import jakarta.persistence.*;

@Entity
@Table(name = "TL_IFMS_EXPENDITURE_DEDUCTION_23_07_2026", schema = "DEV_EGOV_DATA")
public class TlIfmsExpenditureDeduction {

    @Id
    @Column(name = "DH_ID", nullable = false)
    private BigDecimal dhId;

    @Column(name = "WFOID", length = 100)
    private String wfoid;

    @Column(name = "DEDUCTION_HEAD", length = 100)
    private String deductionHead;

    @Column(name = "FUNCTION_HEAD", length = 100)
    private String functionHead;

    @Column(name = "DEDUCTED_AMOUNT")
    private BigDecimal deductedAmount;

    @Column(name = "RATE")
    private BigDecimal rate;

    @Column(name = "DEDUCTION_AMOUNT")
    private BigDecimal deductionAmount;

    @Column(name = "REMARKS", length = 100)
    private String remarks;

    @Column(name = "VENDOR_ID", length = 100)
    private String vendorId;


    public BigDecimal getDhId() {
        return dhId;
    }

    public void setDhId(BigDecimal dhId) {
        this.dhId = dhId;
    }

    public String getWfoid() {
        return wfoid;
    }

    public void setWfoid(String wfoid) {
        this.wfoid = wfoid;
    }

    public String getDeductionHead() {
        return deductionHead;
    }

    public void setDeductionHead(String deductionHead) {
        this.deductionHead = deductionHead;
    }

    public String getFunctionHead() {
        return functionHead;
    }

    public void setFunctionHead(String functionHead) {
        this.functionHead = functionHead;
    }

    public BigDecimal getDeductedAmount() {
        return deductedAmount;
    }

    public void setDeductedAmount(BigDecimal deductedAmount) {
        this.deductedAmount = deductedAmount;
    }

    public BigDecimal getRate() {
        return rate;
    }

    public void setRate(BigDecimal rate) {
        this.rate = rate;
    }

    public BigDecimal getDeductionAmount() {
        return deductionAmount;
    }

    public void setDeductionAmount(BigDecimal deductionAmount) {
        this.deductionAmount = deductionAmount;
    }

    public String getRemarks() {
        return remarks;
    }

    public void setRemarks(String remarks) {
        this.remarks = remarks;
    }

    public String getVendorId() {
        return vendorId;
    }

    public void setVendorId(String vendorId) {
        this.vendorId = vendorId;
    }
}