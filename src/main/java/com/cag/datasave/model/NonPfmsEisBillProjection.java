package com.cag.datasave.model;

import java.math.BigDecimal;
import java.util.Date;

public interface NonPfmsEisBillProjection {

    // =========================================================
    // BEAMS_EXP_BOOKING_2425
    // =========================================================

    Long getId();

    String getFinyear();

    String getGrantNo();

    String getMajorhdCode();

    String getSubmajorhdCode();

    String getMinorhdCode();

    String getSubhdCode();

    String getDetailhdCode();

    String getDdoCode();

    String getGroupId();

    String getObjCode();

    String getSubobjCode();

    String getSubSubobjCode();

    Date getBillDate();

    String getBillNo();

    BigDecimal getExpI();

    String getRemarkI();

    BigDecimal getExpA();

    String getRemarkA();

    BigDecimal getExpF();

    String getRemarkF();

    Integer getExpCreatedId();

    String getBudgetCat();

    String getParentDdoCode();

    String getBookingtype();


    // =========================================================
    // PFMS_EISDATA_2425
    // =========================================================

    Integer getEisId();

    String getFinancialYear();

    String getEisDdoCode();

    String getSanctionNumber();

    Date getSanctionDate();

    BigDecimal getSanctionAmount();

    String getEisBillNumber();

    Date getEisBillDate();

    String getVoucherNumber();

    Date getVoucherDate();

    String getExtBillNumber();

    String getEisGrantNo();

    String getFuncHeadNo();

    String getObjectCode();

    String getCategoryCode();

    BigDecimal getAccountingHeadAmount();

    Date getLoadDate();

    Boolean getIbemsIntegrated();

    Integer getIbemsId();

    String getUpdatedBy();

    Date getCreateDate();

    Date getUpdatedDate();
}
