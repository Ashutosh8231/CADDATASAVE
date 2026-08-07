package com.cag.datasave.model;

public interface NonPfmsEsiBillProjection {

    // ---- beb columns ----
    Long getId();
    String getGrantNo();
    String getMajorhdCode();
    String getSubmajorhdCode();
    String getMinorhdCode();
    String getSubhdCode();
    String getDdoCode();
    String getDetailhdCode();
    String getFinyear();
    String getGroupId();
    String getBudgetCat();
    String getObjCode();
    String getSubobjCode();
    String getSubSubobjCode();
    String getBillNo();
    java.util.Date getBillDate();
    String getParentDdoCode();
    String getRemarkF();
    java.math.BigDecimal getExpF();
    java.math.BigDecimal getExpA();
    java.math.BigDecimal getExpI();
    String getBookingtype();
    Long getExpCreatedId();

    // ---- eisd columns ----
    Long getIbemsId();
    java.math.BigDecimal getAccountingHeadAmount();
    String getExtBillNumber();
    String getCategoryCode();
    java.math.BigDecimal getSanctionAmount();
    java.util.Date getSanctionDate();
    String getSanctionNumber();
    java.util.Date getVoucherDate();
    String getVoucherNumber();
}