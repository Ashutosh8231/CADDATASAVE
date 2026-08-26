package com.cag.datasave.model;

import java.math.BigDecimal;
import java.util.Date;

public interface PfmsExpenditureProjection {

    // =========================================================
    // BEAMS_EXP_BOOKING_2425
    // =========================================================

    Long getId();

    String getAcHead();

    String getBeneficial();

    Date getBillDate();

    String getBillDetails();

    String getBillNo();

    String getBookingtype();

    String getBudgetCat();

    Date getChkDate();

    String getChkNumber();

    String getDdoCode();

    String getDetailhdCode();

    BigDecimal getExpA();

    Integer getExpCreatedId();

    BigDecimal getExpF();

    BigDecimal getExpI();

    Date getFinalDate();

    String getFinyear();

    Boolean getFlagA();

    Boolean getFlagF();

    String getGrantNo();

    String getGroupId();

    String getMajorhdCode();

    String getMinorhdCode();

    String getObjCode();

    String getParentDdoCode();

    String getRemarkA();

    String getRemarkF();

    String getRemarkI();

    String getSubSubobjCode();

    String getSubhdCode();

    String getSubmajorhdCode();

    String getSubobjCode();

    String getUpdateBy();

    Date getUpdateDate();


    // =========================================================
    // BEAMS_SANCTIONS_2425
    // =========================================================

    Integer getBemsExpId();

    String getBankTransactionId();

    Date getSanctionBillDate();

    String getSanctionBillNo();

    String getBillStatus();

    String getBillType();

    Date getChequeDate();

    String getChequeNumber();

    String getCreatedBy();

    String getErrorDesc();

    String getFinYear();

    String getGemBillRefNo();

    String getGemsBill();

    Integer getIdentifierCounter();

    Date getIfdDate();

    String getIfdNumber();

    Integer getIsGemBill();

    Date getNpbDate();

    Integer getPaymentMode();

    Date getPfmsBillDate();

    String getPfmsBillNumber();

    Date getPfmsTokenDate();

    Integer getPfmsTokenNumber();

    String getPfmsUniqCode();

    Date getPfmsVoucherDate();

    String getPfmsVoucherNumber();

    String getSancUniqueIdentifier();

    BigDecimal getSanctionAmount();

    BigDecimal getSanctionAmountC();

    BigDecimal getSanctionAmountI();

    String getSanctionDdoCode();

    Date getSanctionDate();

    String getSanctionNo();

    Integer getSanctionType();

    String getStatus();

    Integer getStatusDelete();

    String getSanctionUpdateBy();

    Date getSanctionUpdateDate();

    String getVbCategory();


    // =========================================================
    // BENEFICIALY_PAYMENT_2425
    // =========================================================

    Long getPaymentId();

    String getBankAccountNo();

    String getPaymentBankTransactionId();

    Integer getBemsId();

    Date getPaymentChequeDate();

    String getPaymentChequeNumber();

    Integer getDelMark();

    BigDecimal getGrossAmount();

    BigDecimal getGrossAmountC();

    BigDecimal getGrossAmountI();

    String getIfscCode();

    String getInvoiceNo();

    BigDecimal getNetAmount();

    BigDecimal getNetAmountC();

    BigDecimal getNetAmountI();

    String getPaymentPfmsUniqCode();

    String getRemarks();

    BigDecimal getTaxableAmount();

    BigDecimal getTotDeductionAmount();

    String getPaymentUpdateBy();

    Date getPaymentUpdateDate();

    String getPfmsUniqcode();

    String getBankTransactionid();

    String getChequenumber();

    String getChequedate();

    Double getTotdeductionamount();
    
    String getLegacyPfmsUniqCode();
    String getLegacyBankTransactionId();
    String getLegacyChequeNumber();
    String getLegacyChequeDate();
    Double getLegacyTotDeductionAmount();
    String getSanctionFinYear(); 

//    // =========================================================
//    // BEAMS_DEDUCTIONS_2425
//    // =========================================================
//
//    Integer getDeductionId();
//
//    BigDecimal getDeductionAmount();
//
//    BigDecimal getAmountC();
//
//    BigDecimal getAmountDedCal();
//
//    BigDecimal getAmountI();
//
//    Integer getDeductionBemsExpId();
//
//    String getCategory();
//
//    String getDeductionDdoCode();
//
//    BigDecimal getDedRate();
//
//    Integer getDeductionDelMark();
//
//    String getFunctionHead();
//
//    String getDeductionGrantNo();
//
//    String getObjhead();
//
//    String getDeductionPfmsUniqCode();
//
//    String getDeductionRemark();
//
//    String getStatusPfms();
//
//    String getDeductionUpdateBy();
//
//    Date getDeductionUpdateDate();
//
//    String getPfmsUniqcodeDeduction();
//
//    String getGrantno();
//
//    String getFunctionhead();
//
//    String getStatuspfms();
//
//    String getDelmark();
//
//    String getAmountdedcal();
}