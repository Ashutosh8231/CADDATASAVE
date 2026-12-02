package com.cag.datasave.model.bio;


import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import java.math.BigDecimal;

@Entity
@Table(name = "DDG_Budget_mst_2627_PROD", schema = "DEV_EGOV_DATA")
public class DdgBudgetMst {
	
    @Id
    @Column(name = "ID")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "Fin_year", nullable = false, length = 9)
    private String finYear;

    @Column(name = "Grant_no", nullable = false, length = 3)
    private String grantNo;

    @Column(name = "Ac_head", nullable = false, length = 16)
    private String acHead;

    @Column(name = "BE_amt", precision = 18, scale = 2)
    private BigDecimal beAmt;

    @Column(name = "RE_amt", precision = 18, scale = 2)
    private BigDecimal reAmt;

    @Column(name = "BE_amt_next_year", precision = 18, scale = 2)
    private BigDecimal beAmtNextYear;


    public String getFinYear() {
        return finYear;
    }

    public void setFinYear(String finYear) {
        this.finYear = finYear;
    }

    public String getGrantNo() {
        return grantNo;
    }

    public void setGrantNo(String grantNo) {
        this.grantNo = grantNo;
    }

    public String getAcHead() {
        return acHead;
    }

    public void setAcHead(String acHead) {
        this.acHead = acHead;
    }

    public BigDecimal getBeAmt() {
        return beAmt;
    }

    public void setBeAmt(BigDecimal beAmt) {
        this.beAmt = beAmt;
    }

    public BigDecimal getReAmt() {
        return reAmt;
    }

    public void setReAmt(BigDecimal reAmt) {
        this.reAmt = reAmt;
    }

    public BigDecimal getBeAmtNextYear() {
        return beAmtNextYear;
    }

    public void setBeAmtNextYear(BigDecimal beAmtNextYear) {
        this.beAmtNextYear = beAmtNextYear;
    }
}