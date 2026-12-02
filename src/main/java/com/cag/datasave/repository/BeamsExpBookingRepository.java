package com.cag.datasave.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.cag.datasave.model.NonPfmsEisBillProjection;
import com.cag.datasave.model.PfmsExpenditureProjection;
import com.cag.datasave.model.bio.BeamsExpBooking;

public interface BeamsExpBookingRepository extends JpaRepository<BeamsExpBooking, Long> {
    @Query(value = """
SELECT *
FROM DEV_EGOV_DATA.Beams_exp_booking_2627_PROD beb
WHERE beb.bookingtype in ('D')
  AND NOT EXISTS (
      SELECT 1
      FROM DEV_EGOV_DATA.Beams_Sanctions_2627_PROD bs
      WHERE bs.BemsEXPID = beb.exp_created_id
  )
            """, nativeQuery = true)
        List<BeamsExpBooking> findUnmappedNonPfmsRefund();
    
    @Query(value = """
          SELECT beb.*
FROM dev_egov_data.Beams_exp_booking_2627_PROD beb
WHERE beb.bookingtype IN ('B','R')
AND beb.chk_date IS NULL
  AND NOT EXISTS (
        SELECT 1
        FROM dev_egov_data.pfmsEISdata_2627_PROD eisd
        WHERE eisd.IBEMSID = beb.exp_created_id
  )
  AND NOT EXISTS (
        SELECT 1
        FROM dev_egov_data.Beams_Sanctions_2627_PROD bs
        WHERE bs.BemsEXPID = beb.exp_created_id
  ) and not EXISTS (
    SELECT 1
    FROM dev_egov_data.pfms_gemsdata_2627_PROD gd
    WHERE gd.IbemsId = beb.exp_created_id
)
            """, nativeQuery = true)
       List<BeamsExpBooking> findUnmappedNonPfmsBookings();
    
    @Query(value = """
            SELECT beb.*
            FROM dev_egov_data.Beams_exp_booking_2627_PROD_clone beb
            WHERE beb.finyear = '2026-2027'
              AND EXISTS (
                    SELECT 1
                    FROM dev_egov_data.beams_exp_note_2627 n
                    WHERE n.exp_booked_id = beb.exp_created_id
                      AND n.stauscode = 'Finalized'
                      AND n.notedate >= DATE '2026-04-01'
                      AND n.notedate <  DATE '2026-11-01'
              )
            ORDER BY beb.exp_created_id, beb.id
            """, nativeQuery = true)
    List<BeamsExpBooking> findUnmappedExpBooking();

    @Query(value = """
            SELECT n.exp_booked_id,
                   MAX(n.notedate) AS note_date
            FROM dev_egov_data.beams_exp_note_2627 n
            WHERE n.stauscode = 'Finalized'
              AND n.notedate >= DATE '2026-04-01'
              AND n.notedate <  DATE '2026-11-01'
              AND EXISTS (
                    SELECT 1
                    FROM dev_egov_data.Beams_exp_booking_2627_PROD_clone beb
                    WHERE beb.exp_created_id = n.exp_booked_id
                      AND beb.finyear = '2026-2027'
              )
            GROUP BY n.exp_booked_id
            """, nativeQuery = true)
    List<Object[]> findFinalizedNoteDates();
      
    
    
    
    @Query(value = """
    	       	    SELECT

    	        /* =====================================================
    	           BEAMS EXP BOOKING
    	           ===================================================== */

    	        beb.ID                  AS id,
    	        beb.FINYEAR             AS finyear,
    	        beb.GRANT_NO            AS grantNo,
    	        beb.MAJORHD_CODE        AS majorhdCode,
    	        beb.SUBMAJORHD_CODE     AS submajorhdCode,
    	        beb.MINORHD_CODE        AS minorhdCode,
    	        beb.SUBHD_CODE          AS subhdCode,
    	        beb.DETAILHD_CODE       AS detailhdCode,
    	        beb.DDO_CODE            AS ddoCode,
    	        beb.GROUP_ID            AS groupId,
    	        beb.OBJ_CODE            AS objCode,
    	        beb.SUBOBJ_CODE         AS subobjCode,
    	        beb.SUB_SUBOBJ_CODE     AS subSubobjCode,
    	        beb.BILL_DATE           AS billDate,
    	        beb.BILL_NO             AS billNo,

    	        beb.EXP_I               AS expI,
    	        beb.REMARK_I            AS remarkI,

    	        beb.EXP_A               AS expA,
    	        beb.REMARK_A            AS remarkA,

    	        beb.EXP_F               AS expF,
    	        beb.REMARK_F            AS remarkF,

    	        beb.EXP_CREATED_ID      AS expCreatedId,

    	        beb.BUDGET_CAT          AS budgetCat,
    	        beb.PARENT_DDO_CODE     AS parentDdoCode,
    	        beb.BOOKINGTYPE         AS bookingtype,


    	        /* =====================================================
    	           PFMS EIS DATA
    	           ===================================================== */

    	        eisd.ID                         AS eisId,
    	        eisd.FINANCIAL_YEAR             AS financialYear,
    	        eisd.DDOCODE                    AS eisDdoCode,

    	        eisd.SANCTION_NUMBER            AS sanctionNumber,
    	        eisd.SANCTION_DATE              AS sanctionDate,
    	        eisd.SANCTION_AMOUNT            AS sanctionAmount,

    	        eisd.BILL_NUMBER                AS eisBillNumber,
    	        eisd.BILL_DATE                  AS eisBillDate,

    	        eisd.VOUCHER_NUMBER             AS voucherNumber,
    	        eisd.VOUCHER_DATE               AS voucherDate,

    	        eisd.EXT_BILL_NUMBER            AS extBillNumber,

    	        eisd.GRANT_NO                   AS eisGrantNo,
    	        eisd.FUNC_HEAD_NO               AS funcHeadNo,
    	        eisd.OBJECT_CODE                AS objectCode,
    	        eisd.CATEGORY_CODE              AS categoryCode,

    	        eisd.ACCOUNITNG_HEAD_AMOUNT     AS accountingHeadAmount,

    	        eisd.LOAD_DATE                  AS loadDate,
    	        eisd.IBEMS_INTEGRATED           AS ibemsIntegrated,
    	        eisd.IBEMS_ID                   AS ibemsId,

    	        eisd.UPDATD_BY                  AS updatedBy,
    	        eisd.CREATE_DATE                AS createDate,
    	        eisd.UPDATED_DATE               AS updatedDate


    	    FROM DEV_EGOV_DATA.BEAMS_EXP_BOOKING_2627_PROD beb

    	     JOIN DEV_EGOV_DATA.PFMSEISDATA_2627_PROD eisd
    	        ON eisd.IBEMSID = beb.EXP_CREATED_ID
                and beb.bookingtype in ('R','B')
    	    WHERE NOT EXISTS (
    	        SELECT 1
    	        FROM DEV_EGOV_DATA.BEAMS_SANCTIONS_2627_PROD bs
    	        WHERE bs.BEMSEXPID = beb.EXP_CREATED_ID
    	    )
    	    """, nativeQuery = true)
    	List<NonPfmsEisBillProjection> findUnmappedNonPfmsEISBill();
    
    
    
    
    
    
    
    
    
    
    @Query(value = """
   SELECT
        beb.ID                  AS id,
        beb.AC_HEAD             AS acHead,
        beb.BENEFICIAL          AS beneficial,
        beb.BILL_DATE           AS billDate,
        beb.BILL_DETAILS        AS billDetails,
        beb.BILL_NO             AS billNo,
        beb.BOOKINGTYPE         AS bookingtype,
        beb.BUDGET_CAT          AS budgetCat,
        beb.CHK_DATE            AS chkDate,
        beb.CHK_NUMBER          AS chkNumber,
        beb.DDO_CODE            AS ddoCode,
        beb.DETAILHD_CODE       AS detailhdCode,
        beb.EXP_A               AS expA,
        beb.EXP_CREATED_ID      AS expCreatedId,
        beb.EXP_F               AS expF,
        beb.EXP_I               AS expI,
        beb.FINAL_DATE          AS finalDate,
        beb.FINYEAR             AS finyear,
        beb.FLAG_A              AS flagA,
        beb.FLAG_F              AS flagF,
        beb.GRANT_NO            AS grantNo,
        beb.GROUP_ID            AS groupId,
        beb.MAJORHD_CODE        AS majorhdCode,
        beb.MINORHD_CODE        AS minorhdCode,
        beb.OBJ_CODE            AS objCode,
        beb.PARENT_DDO_CODE     AS parentDdoCode,
        beb.REMARK_A            AS remarkA,
        beb.REMARK_F            AS remarkF,
        beb.REMARK_I            AS remarkI,
        beb.SUB_SUBOBJ_CODE     AS subSubobjCode,
        beb.SUBHD_CODE          AS subhdCode,
        beb.SUBMAJORHD_CODE     AS submajorhdCode,
        beb.SUBOBJ_CODE         AS subobjCode,
        beb.UPDATE_BY            AS updateBy,
        beb.UPDATE_DATE          AS updateDate,
        bs.BANK_TRANSACTIONID   AS bankTransactionId,
        bs.BILL_DATE            AS sanctionBillDate,
        bs.BILL_NO              AS sanctionBillNo,
        bs.BILL_STATUS          AS billStatus,
        bs.BILL_TYPE            AS billType,
        bs.CHEQUE_DATE          AS chequeDate,
        bs.CHEQUE_NUMBER        AS chequeNumber,
        bs.CREATED_BY           AS createdBy,
        bs.ERROR_DESC           AS errorDesc,
        bs.FIN_YEAR             AS finYear,
        bs.GEM_BILL_REF_NO      AS gemBillRefNo,
        bs.GEMS_BILL            AS gemsBill,
        bs.IDENTIFIER_COUNTER   AS identifierCounter,
        bs.IFDDATE              AS ifdDate,
        bs.IFDNUMBER            AS ifdNumber,
        bs.IS_GEM_BILL          AS isGemBill,
        bs.NPBDATE              AS npbDate,
        bs.PAYMENT_MODE         AS paymentMode,
        bs.PFMS_BILL_DATE       AS pfmsBillDate,
        bs.PFMS_BILL_NUMBER     AS pfmsBillNumber,
        bs.PFMSTOKEN_DATE       AS pfmsTokenDate,
        bs.PFMS_TOKEN_NUMBER    AS pfmsTokenNumber,
        bs.PFMSUNIQ_CODE        AS pfmsUniqCode,
        bs.PFMS_VOUCHER_DATE    AS pfmsVoucherDate,
        bs.PFMS_VOUCHER_NUMBER  AS pfmsVoucherNumber,
        bs.SANC_UNIQUE_IDENTIFIER AS sancUniqueIdentifier,
        bs.SANCTION_AMOUNT      AS sanctionAmount,
        bs.SANCTION_AMOUNT_C    AS sanctionAmountC,
        bs.SANCTION_AMOUNT_I    AS sanctionAmountI,
        bs.SANCTIONDDOCODE      AS sanctionDdoCode,
        bs.SANCTION_DATE        AS sanctionDate,
        bs.SANCTION_NO          AS sanctionNo,
        bs.SANCTION_TYPE        AS sanctionType,
        bs.STATUS               AS status,
        bs.STATUS_DELETE        AS statusDelete,
        bs.UPDATE_BY            AS sanctionUpdateBy,
        bs.UPDATE_DATE          AS sanctionUpdateDate,
        bs.VBCATEGORY           AS vbCategory,
        bp.BANK_ACCOUNT_NO      AS bankAccountNo,
        bp.BANK_TRANSACTIONID   AS paymentBankTransactionId,
        bp.BEMSID               AS bemsId,
        bp.CHEQUE_DATE          AS paymentChequeDate,
        bp.CHEQUE_NUMBER        AS paymentChequeNumber,
        bp.DEL_MARK             AS delMark,
        bp.GROSS_AMOUNT         AS grossAmount,
        bp.GROSS_AMOUNT_C       AS grossAmountC,
        bp.GROSS_AMOUNT_I       AS grossAmountI,
        bp.IFSC_CODE            AS ifscCode,
        bp.INVOICE_NO           AS invoiceNo,
        bp.NET_AMOUNT           AS netAmount,
        bp.NET_AMOUNT_C         AS netAmountC,
        bp.NET_AMOUNT_I         AS netAmountI,
        bp.PFMSUNIQ_CODE        AS paymentPfmsUniqCode,
        bp.REMARKS              AS remarks,
        bp.TAXABLE_AMOUNT       AS taxableAmount,
        bp.TOT_DEDUCTION_AMOUNT AS totDeductionAmount,
        bp.UPDATE_BY            AS paymentUpdateBy,
        bp.UPDATE_DATE          AS paymentUpdateDate,
        bp.PFMSUNIQCODE         AS pfmsUniqcode,
        bp.BANKTRANSACTIONID    AS bankTransactionid,
        bp.CHEQUENUMBER         AS chequenumber,
        bp.CHEQUEDATE           AS chequedate,
        bp.TOTDEDUCTIONAMOUNT   AS totdeductionamount
    FROM
        DEV_EGOV_DATA.BEAMS_EXP_BOOKING_2425 beb  
    INNER JOIN
        DEV_EGOV_DATA.BEAMS_SANCTIONS_2425 bs     
            ON bs.BEMSEXPID = beb.EXP_CREATED_ID  
    INNER JOIN
        DEV_EGOV_DATA.BENEFICIALY_PAYMENT_2425 bp     
            ON bp.BEMSID = beb.EXP_CREATED_ID
    	    """, nativeQuery = true)
    	List<PfmsExpenditureProjection> findPfmsBookingsWithFullData();

    
    
    @Query(value = """
    SELECT
    id, acHead, beneficial, billDate, billDetails, billNo, bookingtype,
    budgetCat, chkDate, chkNumber, ddoCode, detailhdCode, expA, expCreatedId,
    expF, expI, finalDate, finyear, flagA, flagF, grantNo, groupId,
    majorhdCode, minorhdCode, objCode, parentDdoCode, remarkA, remarkF,
    remarkI, subSubobjCode, subhdCode, submajorhdCode, subobjCode,
    updateBy, updateDate,
    bemsExpId, bankTransactionId, sanctionBillDate, sanctionBillNo,
    billStatus, billType, chequeDate, chequeNumber, createdBy, errorDesc,
    sanctionFinYear, gemBillRefNo, gemsBill, identifierCounter, ifdDate, ifdNumber,
    isGemBill, npbDate, paymentMode, pfmsBillDate, pfmsBillNumber,
    pfmsTokenDate, pfmsTokenNumber, pfmsUniqCode, pfmsVoucherDate,
    pfmsVoucherNumber, sancUniqueIdentifier, sanctionAmount, sanctionAmountC,
    sanctionAmountI, sanctionDdoCode, sanctionDate, sanctionNo, sanctionType,
    status, statusDelete, sanctionUpdateBy, sanctionUpdateDate, vbCategory,
    paymentId, bankAccountNo, paymentBankTransactionId, bemsId,
    paymentChequeDate, paymentChequeNumber, delMark, grossAmount,
    grossAmountC, grossAmountI, ifscCode, invoiceNo, netAmount, netAmountC,
    netAmountI, paymentPfmsUniqCode, remarks, taxableAmount,
    totDeductionAmount, paymentUpdateBy, paymentUpdateDate,
    legacyPfmsUniqCode, legacyBankTransactionId, legacyChequeNumber,
    legacyChequeDate, legacyTotDeductionAmount
FROM (
    SELECT

        /* =====================================================
           BEAMS_EXP_BOOKING_2425
           ===================================================== */

        beb.ID                  AS id,
        beb.AC_HEAD             AS acHead,
        beb.BENEFICIAL          AS beneficial,
        beb.BILL_DATE           AS billDate,
        beb.BILL_DETAILS        AS billDetails,
        beb.BILL_NO             AS billNo,
        beb.BOOKINGTYPE         AS bookingtype,
        beb.BUDGET_CAT          AS budgetCat,
        beb.CHK_DATE            AS chkDate,
        beb.CHK_NUMBER          AS chkNumber,
        beb.DDO_CODE            AS ddoCode,
        beb.DETAILHD_CODE       AS detailhdCode,
        beb.EXP_A               AS expA,
        beb.EXP_CREATED_ID      AS expCreatedId,
        beb.EXP_F               AS expF,
        beb.EXP_I               AS expI,
        beb.FINAL_DATE          AS finalDate,
        beb.FINYEAR             AS finyear,
        beb.FLAG_A              AS flagA,
        beb.FLAG_F              AS flagF,
        beb.GRANT_NO            AS grantNo,
        beb.GROUP_ID            AS groupId,
        beb.MAJORHD_CODE        AS majorhdCode,
        beb.MINORHD_CODE        AS minorhdCode,
        beb.OBJ_CODE            AS objCode,
        beb.PARENT_DDO_CODE     AS parentDdoCode,
        beb.REMARK_A            AS remarkA,
        beb.REMARK_F            AS remarkF,
        beb.REMARK_I            AS remarkI,
        beb.SUB_SUBOBJ_CODE     AS subSubobjCode,
        beb.SUBHD_CODE          AS subhdCode,
        beb.SUBMAJORHD_CODE     AS submajorhdCode,
        beb.SUBOBJ_CODE         AS subobjCode,
        beb.UPDATE_BY           AS updateBy,
        beb.UPDATE_DATE         AS updateDate,

        /* =====================================================
           BEAMS_SANCTIONS_2425
           ===================================================== */

        bs.BEMSEXPID            AS bemsExpId,
        bs.BANK_TRANSACTIONID   AS bankTransactionId,
        bs.BILL_DATE            AS sanctionBillDate,
        bs.BILL_NO              AS sanctionBillNo,
        bs.BILL_STATUS          AS billStatus,
        bs.BILL_TYPE            AS billType,
        bs.CHEQUE_DATE          AS chequeDate,
        bs.CHEQUE_NUMBER        AS chequeNumber,
        bs.CREATED_BY           AS createdBy,
        bs.ERROR_DESC           AS errorDesc,
        bs.FIN_YEAR             AS sanctionFinYear,
        bs.GEM_BILL_REF_NO      AS gemBillRefNo,
        bs.GEMS_BILL            AS gemsBill,
        bs.IDENTIFIER_COUNTER   AS identifierCounter,
        bs.IFDDATE              AS ifdDate,
        bs.IFDNUMBER            AS ifdNumber,
        bs.IS_GEM_BILL          AS isGemBill,
        bs.NPBDATE              AS npbDate,
        bs.PAYMENT_MODE         AS paymentMode,
        bs.PFMS_BILL_DATE       AS pfmsBillDate,
        bs.PFMS_BILL_NUMBER     AS pfmsBillNumber,
        bs.PFMSTOKEN_DATE       AS pfmsTokenDate,
        bs.PFMS_TOKEN_NUMBER    AS pfmsTokenNumber,
        bs.PFMSUNIQ_CODE        AS pfmsUniqCode,
        bs.PFMS_VOUCHER_DATE    AS pfmsVoucherDate,
        bs.PFMS_VOUCHER_NUMBER  AS pfmsVoucherNumber,
        bs.SANC_UNIQUE_IDENTIFIER AS sancUniqueIdentifier,
        bs.SANCTION_AMOUNT      AS sanctionAmount,
        bs.SANCTION_AMOUNT_C    AS sanctionAmountC,
        bs.SANCTION_AMOUNT_I    AS sanctionAmountI,
        bs.SANCTIONDDOCODE      AS sanctionDdoCode,
        bs.SANCTION_DATE        AS sanctionDate,
        bs.SANCTION_NO          AS sanctionNo,
        bs.SANCTION_TYPE        AS sanctionType,
        bs.STATUS               AS status,
        bs.STATUS_DELETE        AS statusDelete,
        bs.UPDATE_BY            AS sanctionUpdateBy,
        bs.UPDATE_DATE          AS sanctionUpdateDate,
        bs.VBCATEGORY           AS vbCategory,

        /* =====================================================
           BENEFICIALY_PAYMENT_2425
           ===================================================== */

        bp.ID                   AS paymentId,
        bp.BANK_ACCOUNT_NO      AS bankAccountNo,
        bp.BANK_TRANSACTIONID   AS paymentBankTransactionId,
        bp.BEMSID               AS bemsId,
        bp.CHEQUE_DATE          AS paymentChequeDate,
        bp.CHEQUE_NUMBER        AS paymentChequeNumber,
        bp.DEL_MARK             AS delMark,
        bp.GROSS_AMOUNT         AS grossAmount,
        bp.GROSS_AMOUNT_C       AS grossAmountC,
        bp.GROSS_AMOUNT_I       AS grossAmountI,
        bp.IFSC_CODE            AS ifscCode,
        bp.INVOICE_NO           AS invoiceNo,
        bp.NET_AMOUNT           AS netAmount,
        bp.NET_AMOUNT_C         AS netAmountC,
        bp.NET_AMOUNT_I         AS netAmountI,
        bp.PFMSUNIQCODE        AS paymentPfmsUniqCode,
        bp.REMARKS              AS remarks,
        bp.TAXABLE_AMOUNT       AS taxableAmount,
        bp.TOT_DEDUCTION_AMOUNT AS totDeductionAmount,
        bp.UPDATE_BY            AS paymentUpdateBy,
        bp.UPDATE_DATE          AS paymentUpdateDate,

        /* Legacy/duplicate columns on BENEFICIALY_PAYMENT_2425 --
           renamed to avoid case-insensitive alias collisions */
        bp.PFMSUNIQCODE         AS legacyPfmsUniqCode,
        bp.BANKTRANSACTIONID    AS legacyBankTransactionId,
        bp.CHEQUENUMBER         AS legacyChequeNumber,
        bp.CHEQUEDATE           AS legacyChequeDate,
        bp.TOTDEDUCTIONAMOUNT   AS legacyTotDeductionAmount,

        /* =====================================================
           DEDUPE SANCTIONS ONLY
           ===================================================== */

        ROW_NUMBER() OVER (
            PARTITION BY beb.ID, bp.ID
            ORDER BY bs.SANCTION_DATE DESC
        ) AS sanction_rn

    FROM DEV_EGOV_DATA.BEAMS_EXP_BOOKING_2627 beb

    INNER JOIN DEV_EGOV_DATA.BEAMS_SANCTIONS_2627 bs
        ON bs.BEMSEXPID = beb.EXP_CREATED_ID
       AND beb.BOOKINGTYPE = 'B'
       AND (bs.Gems_bill = 'N' OR bs.Gems_bill = 'NULL')

    INNER JOIN DEV_EGOV_DATA.BENEFICIALY_PAYMENT_2627 bp
        ON bp.BEMSID = beb.EXP_CREATED_ID

    WHERE NOT EXISTS (
        SELECT 1
        FROM DEV_EGOV_DATA.pfms_Gemsdata_2627 gd
        WHERE gd.Ibems_Id = beb.EXP_CREATED_ID
    )

) ranked
WHERE ranked.sanction_rn = 1
    	    """, nativeQuery = true)
    	List<PfmsExpenditureProjection> findPfmsBookingsWithFullData1();
    
    
    
    
    
    
    
    
    @Query(value = """
    	    SELECT
    	        id, acHead, beneficial, billDate, billDetails, billNo, bookingtype,
    	        budgetCat, chkDate, chkNumber, ddoCode, detailhdCode, expA, expCreatedId,
    	        expF, expI, finalDate, finyear, flagA, flagF, grantNo, groupId,
    	        majorhdCode, minorhdCode, objCode, parentDdoCode, remarkA, remarkF,
    	        remarkI, subSubobjCode, subhdCode, submajorhdCode, subobjCode,
    	        updateBy, updateDate,
    	        bemsExpId, bankTransactionId, sanctionBillDate, sanctionBillNo,
    	        billStatus, billType, chequeDate, chequeNumber, createdBy, errorDesc,
    	        sanctionFinYear, gemBillRefNo, gemsBill, identifierCounter, ifdDate, ifdNumber,
    	        isGemBill, npbDate, paymentMode, pfmsBillDate, pfmsBillNumber,
    	        pfmsTokenDate, pfmsTokenNumber, pfmsUniqCode, pfmsVoucherDate,
    	        pfmsVoucherNumber, sancUniqueIdentifier, sanctionAmount, sanctionAmountC,
    	        sanctionAmountI, sanctionDdoCode, sanctionDate, sanctionNo, sanctionType,
    	        status, statusDelete, sanctionUpdateBy, sanctionUpdateDate, vbCategory,
    	        paymentId, bankAccountNo, paymentBankTransactionId, bemsId,
    	        paymentChequeDate, paymentChequeNumber, delMark, grossAmount,
    	        grossAmountC, grossAmountI, ifscCode, invoiceNo, netAmount, netAmountC,
    	        netAmountI, paymentPfmsUniqCode, remarks, taxableAmount,
    	        totDeductionAmount, paymentUpdateBy, paymentUpdateDate
    	    FROM (
    	        SELECT

    	            /* =====================================================
    	               BEAMS_EXP_BOOKING_2425
    	               ===================================================== */

    	            beb.ID                  AS id,
    	            beb.AC_HEAD             AS acHead,
    	            beb.BENEFICIAL          AS beneficial,
    	            beb.BILL_DATE           AS billDate,
    	            beb.BILL_DETAILS        AS billDetails,
    	            beb.BILL_NO             AS billNo,
    	            beb.BOOKINGTYPE         AS bookingtype,
    	            beb.BUDGET_CAT          AS budgetCat,
    	            beb.CHK_DATE            AS chkDate,
    	            beb.CHK_NUMBER          AS chkNumber,
    	            beb.DDO_CODE            AS ddoCode,
    	            beb.DETAILHD_CODE       AS detailhdCode,
    	            beb.EXP_A               AS expA,
    	            beb.EXP_CREATED_ID      AS expCreatedId,
    	            beb.EXP_F               AS expF,
    	            beb.EXP_I               AS expI,
    	            beb.FINAL_DATE          AS finalDate,
    	            beb.FINYEAR             AS finyear,
    	            beb.FLAG_A              AS flagA,
    	            beb.FLAG_F              AS flagF,
    	            beb.GRANT_NO            AS grantNo,
    	            beb.GROUP_ID            AS groupId,
    	            beb.MAJORHD_CODE        AS majorhdCode,
    	            beb.MINORHD_CODE        AS minorhdCode,
    	            beb.OBJ_CODE            AS objCode,
    	            beb.PARENT_DDO_CODE     AS parentDdoCode,
    	            beb.REMARK_A            AS remarkA,
    	            beb.REMARK_F            AS remarkF,
    	            beb.REMARK_I            AS remarkI,
    	            beb.SUB_SUBOBJ_CODE     AS subSubobjCode,
    	            beb.SUBHD_CODE          AS subhdCode,
    	            beb.SUBMAJORHD_CODE     AS submajorhdCode,
    	            beb.SUBOBJ_CODE         AS subobjCode,
    	            beb.UPDATE_BY           AS updateBy,
    	            beb.UPDATE_DATE         AS updateDate,

    	            /* =====================================================
    	               BEAMS_SANCTIONS_2425
    	               ===================================================== */

    	            bs.BEMSEXPID              AS bemsExpId,
    	            bs.BANK_TRANSACTIONID     AS bankTransactionId,
    	            bs.BILL_DATE              AS sanctionBillDate,
    	            bs.BILL_NO                AS sanctionBillNo,
    	            bs.BILL_STATUS            AS billStatus,
    	            bs.BILL_TYPE              AS billType,
    	            bs.CHEQUE_DATE            AS chequeDate,
    	            bs.CHEQUE_NUMBER          AS chequeNumber,
    	            bs.CREATED_BY             AS createdBy,
    	            bs.ERROR_DESC             AS errorDesc,
    	            bs.FIN_YEAR               AS sanctionFinYear,
    	            bs.GEM_BILL_REF_NO        AS gemBillRefNo,
    	            bs.GEMS_BILL              AS gemsBill,
    	            bs.IDENTIFIER_COUNTER     AS identifierCounter,
    	            bs.IFDDATE                AS ifdDate,
    	            bs.IFDNUMBER              AS ifdNumber,
    	            bs.IS_GEM_BILL            AS isGemBill,
    	            bs.NPBDATE                AS npbDate,
    	            bs.PAYMENT_MODE           AS paymentMode,
    	            bs.PFMS_BILL_DATE         AS pfmsBillDate,
    	            bs.PFMS_BILL_NUMBER       AS pfmsBillNumber,
    	            bs.PFMSTOKEN_DATE         AS pfmsTokenDate,
    	            bs.PFMS_TOKEN_NUMBER      AS pfmsTokenNumber,
    	            bs.PFMSUNIQ_CODE           AS pfmsUniqCode,
    	            bs.PFMS_VOUCHER_DATE       AS pfmsVoucherDate,
    	            bs.PFMS_VOUCHER_NUMBER     AS pfmsVoucherNumber,
    	            bs.SANC_UNIQUE_IDENTIFIER  AS sancUniqueIdentifier,
    	            bs.SANCTION_AMOUNT         AS sanctionAmount,
    	            bs.SANCTION_AMOUNT_C       AS sanctionAmountC,
    	            bs.SANCTION_AMOUNT_I       AS sanctionAmountI,
    	            bs.SANCTIONDDOCODE         AS sanctionDdoCode,
    	            bs.SANCTION_DATE           AS sanctionDate,
    	            bs.SANCTION_NO             AS sanctionNo,
    	            bs.SANCTION_TYPE           AS sanctionType,
    	            bs.STATUS                  AS status,
    	            bs.STATUS_DELETE           AS statusDelete,
    	            bs.UPDATE_BY               AS sanctionUpdateBy,
    	            bs.UPDATE_DATE             AS sanctionUpdateDate,
    	            bs.VBCATEGORY              AS vbCategory,

    	            /* =====================================================
    	               BENEFICIALY_PAYMENT_2425
    	               ===================================================== */

    	            bp.ID                     AS paymentId,
    	            bp.BANK_ACCOUNT_NO        AS bankAccountNo,
    	            bp.BANK_TRANSACTIONID     AS paymentBankTransactionId,
    	            bp.BEMSID                 AS bemsId,
    	            bp.CHEQUE_DATE            AS paymentChequeDate,
    	            bp.CHEQUE_NUMBER          AS paymentChequeNumber,
    	            bp.DEL_MARK               AS delMark,
    	            bp.GROSS_AMOUNT           AS grossAmount,
    	            bp.GROSS_AMOUNT_C         AS grossAmountC,
    	            bp.GROSS_AMOUNT_I         AS grossAmountI,
    	            bp.IFSC_CODE              AS ifscCode,
    	            bp.INVOICE_NO             AS invoiceNo,
    	            bp.NET_AMOUNT             AS netAmount,
    	            bp.NET_AMOUNT_C           AS netAmountC,
    	            bp.NET_AMOUNT_I           AS netAmountI,
    	            bp.PFMSUNIQCODE           AS paymentPfmsUniqCode,
    	            bp.REMARKS                AS remarks,
    	            bp.TAXABLE_AMOUNT         AS taxableAmount,
    	            bp.TOT_DEDUCTION_AMOUNT   AS totDeductionAmount,
    	            bp.UPDATE_BY              AS paymentUpdateBy,
    	            bp.UPDATE_DATE            AS paymentUpdateDate,

    	            ROW_NUMBER() OVER (
    	                PARTITION BY beb.ID, bp.ID
    	                ORDER BY bs.SANCTION_DATE DESC
    	            ) AS sanction_rn

    	        FROM DEV_EGOV_DATA.BEAMS_EXP_BOOKING_2627_PROD beb

    	        JOIN DEV_EGOV_DATA.BEAMS_SANCTIONS_2627_PROD bs
    	            ON bs.BEMSEXPID = beb.EXP_CREATED_ID
    	           AND beb.BOOKINGTYPE = 'B'
    	           AND (
    	                bs.GEMS_BILL = 'N'
    	                OR bs.GEMS_BILL = 'NULL'
    	           )

    	         JOIN DEV_EGOV_DATA.BENEFICIALY_PAYMENT_2627_PROD bp   on
    	             bp.BEMSID = beb.EXP_CREATED_ID 

    	        WHERE beb.ID > :lastId

    	          AND NOT EXISTS (
    	              SELECT 1
    	              FROM DEV_EGOV_DATA.PFMS_GEMSDATA_2627_PROD gd
    	              WHERE gd.IBEMSID = beb.EXP_CREATED_ID
    	          )
    	    ) ranked

    	    WHERE ranked.sanction_rn = 1

    	    ORDER BY ranked.id

    	    FETCH FIRST :batchSize ROWS ONLY
    	    
    	    """,
    	    nativeQuery = true)
    	List<PfmsExpenditureProjection> findPfmsBookingsBatch(
    	        @Param("lastId") Long lastId,
    	        @Param("batchSize") int batchSize);
    
    
    
    
    
    
    @Query(value = """
    	    SELECT
    	        id, acHead, beneficial, billDate, billDetails, billNo, bookingtype,
    	        budgetCat, chkDate, chkNumber, ddoCode, detailhdCode, expA, expCreatedId,
    	        expF, expI, finalDate, finyear, flagA, flagF, grantNo, groupId,
    	        majorhdCode, minorhdCode, objCode, parentDdoCode, remarkA, remarkF,
    	        remarkI, subSubobjCode, subhdCode, submajorhdCode, subobjCode,
    	        updateBy, updateDate,
    	        bemsExpId, bankTransactionId, sanctionBillDate, sanctionBillNo,
    	        billStatus, billType, chequeDate, chequeNumber, createdBy, errorDesc,
    	        sanctionFinYear, gemBillRefNo, gemsBill, identifierCounter, ifdDate, ifdNumber,
    	        isGemBill, npbDate, paymentMode, pfmsBillDate, pfmsBillNumber,
    	        pfmsTokenDate, pfmsTokenNumber, pfmsUniqCode, pfmsVoucherDate,
    	        pfmsVoucherNumber, sancUniqueIdentifier, sanctionAmount, sanctionAmountC,
    	        sanctionAmountI, sanctionDdoCode, sanctionDate, sanctionNo, sanctionType,
    	        status, statusDelete, sanctionUpdateBy, sanctionUpdateDate, vbCategory,
    	        paymentId, bankAccountNo, paymentBankTransactionId, bemsId,
    	        paymentChequeDate, paymentChequeNumber, delMark, grossAmount,
    	        grossAmountC, grossAmountI, ifscCode, invoiceNo, netAmount, netAmountC,
    	        netAmountI, paymentPfmsUniqCode, remarks, taxableAmount,
    	        totDeductionAmount, paymentUpdateBy, paymentUpdateDate
    	    FROM (
    	        SELECT

    	            /* =====================================================
    	               BEAMS_EXP_BOOKING
    	               ===================================================== */

    	            beb.ID                  AS id,
    	            beb.AC_HEAD             AS acHead,
    	            beb.BENEFICIAL          AS beneficial,
    	            beb.BILL_DATE           AS billDate,
    	            beb.BILL_DETAILS        AS billDetails,
    	            beb.BILL_NO             AS billNo,
    	            beb.BOOKINGTYPE         AS bookingtype,
    	            beb.BUDGET_CAT          AS budgetCat,
    	            beb.CHK_DATE            AS chkDate,
    	            beb.CHK_NUMBER          AS chkNumber,
    	            beb.DDO_CODE            AS ddoCode,
    	            beb.DETAILHD_CODE       AS detailhdCode,
    	            beb.EXP_A               AS expA,
    	            beb.EXP_CREATED_ID      AS expCreatedId,
    	            beb.EXP_F               AS expF,
    	            beb.EXP_I               AS expI,
    	            beb.FINAL_DATE          AS finalDate,
    	            beb.FINYEAR             AS finyear,
    	            beb.FLAG_A              AS flagA,
    	            beb.FLAG_F              AS flagF,
    	            beb.GRANT_NO            AS grantNo,
    	            beb.GROUP_ID            AS groupId,
    	            beb.MAJORHD_CODE        AS majorhdCode,
    	            beb.MINORHD_CODE        AS minorhdCode,
    	            beb.OBJ_CODE            AS objCode,
    	            beb.PARENT_DDO_CODE     AS parentDdoCode,
    	            beb.REMARK_A            AS remarkA,
    	            beb.REMARK_F            AS remarkF,
    	            beb.REMARK_I            AS remarkI,
    	            beb.SUB_SUBOBJ_CODE     AS subSubobjCode,
    	            beb.SUBHD_CODE          AS subhdCode,
    	            beb.SUBMAJORHD_CODE     AS submajorhdCode,
    	            beb.SUBOBJ_CODE         AS subobjCode,
    	            beb.UPDATE_BY           AS updateBy,
    	            beb.UPDATE_DATE         AS updateDate,

    	            /* =====================================================
    	               BEAMS_SANCTIONS
    	               ===================================================== */

    	            bs.BEMSEXPID              AS bemsExpId,
    	            bs.BANK_TRANSACTIONID     AS bankTransactionId,
    	            bs.BILL_DATE              AS sanctionBillDate,
    	            bs.BILL_NO                AS sanctionBillNo,
    	            bs.BILL_STATUS            AS billStatus,
    	            bs.BILL_TYPE              AS billType,
    	            bs.CHEQUE_DATE            AS chequeDate,
    	            bs.CHEQUE_NUMBER          AS chequeNumber,
    	            bs.CREATED_BY             AS createdBy,
    	            bs.ERROR_DESC             AS errorDesc,
    	            bs.FIN_YEAR               AS sanctionFinYear,
    	            bs.GEM_BILL_REF_NO        AS gemBillRefNo,
    	            bs.GEMS_BILL              AS gemsBill,
    	            bs.IDENTIFIER_COUNTER     AS identifierCounter,
    	            bs.IFDDATE                AS ifdDate,
    	            bs.IFDNUMBER              AS ifdNumber,
    	            bs.IS_GEM_BILL            AS isGemBill,
    	            bs.NPBDATE                AS npbDate,
    	            bs.PAYMENT_MODE           AS paymentMode,
    	            bs.PFMS_BILL_DATE         AS pfmsBillDate,
    	            bs.PFMS_BILL_NUMBER       AS pfmsBillNumber,
    	            bs.PFMSTOKEN_DATE         AS pfmsTokenDate,
    	            bs.PFMS_TOKEN_NUMBER      AS pfmsTokenNumber,
    	            bs.PFMSUNIQ_CODE          AS pfmsUniqCode,
    	            bs.PFMS_VOUCHER_DATE      AS pfmsVoucherDate,
    	            bs.PFMS_VOUCHER_NUMBER    AS pfmsVoucherNumber,
    	            bs.SANC_UNIQUE_IDENTIFIER AS sancUniqueIdentifier,
    	            bs.SANCTION_AMOUNT        AS sanctionAmount,
    	            bs.SANCTION_AMOUNT_C      AS sanctionAmountC,
    	            bs.SANCTION_AMOUNT_I      AS sanctionAmountI,
    	            bs.SANCTIONDDOCODE        AS sanctionDdoCode,
    	            bs.SANCTION_DATE          AS sanctionDate,
    	            bs.SANCTION_NO            AS sanctionNo,
    	            bs.SANCTION_TYPE          AS sanctionType,
    	            bs.STATUS                 AS status,
    	            bs.STATUS_DELETE          AS statusDelete,
    	            bs.UPDATE_BY              AS sanctionUpdateBy,
    	            bs.UPDATE_DATE            AS sanctionUpdateDate,
    	            bs.VBCATEGORY             AS vbCategory,

    	            /* =====================================================
    	               BENEFICIALY_PAYMENT
    	               ===================================================== */

    	            bp.ID                     AS paymentId,
    	            bp.BANK_ACCOUNT_NO        AS bankAccountNo,
    	            bp.BANK_TRANSACTIONID     AS paymentBankTransactionId,
    	            bp.BEMSID                 AS bemsId,
    	            bp.CHEQUE_DATE            AS paymentChequeDate,
    	            bp.CHEQUE_NUMBER          AS paymentChequeNumber,
    	            bp.DEL_MARK               AS delMark,
    	            bp.GROSS_AMOUNT           AS grossAmount,
    	            bp.GROSS_AMOUNT_C         AS grossAmountC,
    	            bp.GROSS_AMOUNT_I         AS grossAmountI,
    	            bp.IFSC_CODE              AS ifscCode,
    	            bp.INVOICE_NO             AS invoiceNo,
    	            bp.NET_AMOUNT             AS netAmount,
    	            bp.NET_AMOUNT_C           AS netAmountC,
    	            bp.NET_AMOUNT_I           AS netAmountI,
    	            bp.PFMSUNIQCODE           AS paymentPfmsUniqCode,
    	            bp.REMARKS                AS remarks,
    	            bp.TAXABLE_AMOUNT         AS taxableAmount,
    	            bp.TOT_DEDUCTION_AMOUNT   AS totDeductionAmount,
    	            bp.UPDATE_BY              AS paymentUpdateBy,
    	            bp.UPDATE_DATE            AS paymentUpdateDate,

    	            ROW_NUMBER() OVER (
    	                PARTITION BY beb.ID, bp.ID
    	                ORDER BY bs.SANCTION_DATE DESC
    	            ) AS sanction_rn

    	        FROM DEV_EGOV_DATA.BEAMS_EXP_BOOKING_2627_PROD beb

    	        JOIN DEV_EGOV_DATA.BEAMS_SANCTIONS_2627_PROD bs
    	            ON bs.BEMSEXPID = beb.EXP_CREATED_ID
    	           AND beb.BOOKINGTYPE = 'B'
    	           AND (
    	                bs.GEMS_BILL = 'N'
    	                OR bs.GEMS_BILL = 'NULL'
    	                OR bs.GEMS_BILL IS NULL          -- CHANGED: added (same as your EXISTS query)
    	           )

    	        JOIN DEV_EGOV_DATA.BENEFICIALY_PAYMENT_2627_PROD bp
    	            ON bp.BEMSID = beb.EXP_CREATED_ID

    	        WHERE beb.ID > :lastId

    	          AND NOT EXISTS (
    	              SELECT 1
    	              FROM DEV_EGOV_DATA.PFMS_GEMSDATA_2627_PROD gd
    	              WHERE gd.IBEMS_ID = beb.EXP_CREATED_ID   -- CHANGED: was gd.IBEMSID (your new query uses Ibems_Id)
    	          )
    	    ) ranked

    	    WHERE ranked.sanction_rn = 1

    	    ORDER BY ranked.id

    	    FETCH FIRST :batchSize ROWS ONLY

    	    """,
    	    nativeQuery = true)
    	List<PfmsExpenditureProjection> findPfmsBookingsBatch2(
    	        @Param("lastId") Long lastId,
    	        @Param("batchSize") int batchSize);
    
    
    
    @Query(value = """
    	    SELECT beb.*
    	    FROM DEV_EGOV_DATA.BEAMS_EXP_BOOKING_2627_PROD beb
    	    WHERE beb.ID > :lastId
    	      AND NOT EXISTS (
    	            SELECT 1
    	            FROM DEV_EGOV_DATA.PFMS_GEMSDATA_2627_PROD gd
    	            WHERE gd.IBEMS_ID = beb.EXP_CREATED_ID
    	      )
    	      AND EXISTS (
    	            SELECT 1
    	            FROM DEV_EGOV_DATA.BEAMS_SANCTIONS_2627_PROD bs
    	            WHERE beb.EXP_CREATED_ID = bs.BEMSEXPID
    	              AND beb.BOOKINGTYPE = 'B'
    	              AND ( bs.GEMS_BILL = 'N'
    	                    OR bs.GEMS_BILL = 'NULL'
    	                    OR bs.GEMS_BILL IS NULL )
    	      )
    	      AND EXISTS (
    	            SELECT 1
    	            FROM DEV_EGOV_DATA.BENEFICIALY_PAYMENT_2627_PROD bp
    	            WHERE beb.EXP_CREATED_ID = bp.BEMSID
    	      )
    	    ORDER BY beb.ID
    	    FETCH FIRST :batchSize ROWS ONLY
    	    """,
    	    nativeQuery = true)
    	List<BeamsExpBooking> findPfmsBookingsBatch6(
    	        @Param("lastId") Long lastId,
    	        @Param("batchSize") int batchSize);
 
    
    
    
    @Query(value = """
    	    SELECT
    	        id, acHead, beneficial, billDate, billDetails, billNo, bookingtype,
    	        budgetCat, chkDate, chkNumber, ddoCode, detailhdCode, expA, expCreatedId,
    	        expF, expI, finalDate, finyear, flagA, flagF, grantNo, groupId,
    	        majorhdCode, minorhdCode, objCode, parentDdoCode, remarkA, remarkF,
    	        remarkI, subSubobjCode, subhdCode, submajorhdCode, subobjCode,
    	        updateBy, updateDate,
    	        bemsExpId, bankTransactionId, sanctionBillDate, sanctionBillNo,
    	        billStatus, billType, chequeDate, chequeNumber, createdBy, errorDesc,
    	        sanctionFinYear, gemBillRefNo, gemsBill, identifierCounter, ifdDate, ifdNumber,
    	        isGemBill, npbDate, paymentMode, pfmsBillDate, pfmsBillNumber,
    	        pfmsTokenDate, pfmsTokenNumber, pfmsUniqCode, pfmsVoucherDate,
    	        pfmsVoucherNumber, sancUniqueIdentifier, sanctionAmount, sanctionAmountC,
    	        sanctionAmountI, sanctionDdoCode, sanctionDate, sanctionNo, sanctionType,
    	        status, statusDelete, sanctionUpdateBy, sanctionUpdateDate, vbCategory,
    	        paymentId, bankAccountNo, paymentBankTransactionId, bemsId,
    	        paymentChequeDate, paymentChequeNumber, delMark, grossAmount,
    	        grossAmountC, grossAmountI, ifscCode, invoiceNo, netAmount, netAmountC,
    	        netAmountI, paymentPfmsUniqCode, remarks, taxableAmount,
    	        totDeductionAmount, paymentUpdateBy, paymentUpdateDate
    	    FROM (
    	        SELECT

    	            /* =====================================================
    	               BEAMS_EXP_BOOKING_2425
    	               ===================================================== */

    	            beb.ID                  AS id,
    	            beb.AC_HEAD             AS acHead,
    	            beb.BENEFICIAL          AS beneficial,
    	            beb.BILL_DATE           AS billDate,
    	            beb.BILL_DETAILS        AS billDetails,
    	            beb.BILL_NO             AS billNo,
    	            beb.BOOKINGTYPE         AS bookingtype,
    	            beb.BUDGET_CAT          AS budgetCat,
    	            beb.CHK_DATE            AS chkDate,
    	            beb.CHK_NUMBER          AS chkNumber,
    	            beb.DDO_CODE            AS ddoCode,
    	            beb.DETAILHD_CODE       AS detailhdCode,
    	            beb.EXP_A               AS expA,
    	            beb.EXP_CREATED_ID      AS expCreatedId,
    	            beb.EXP_F               AS expF,
    	            beb.EXP_I               AS expI,
    	            beb.FINAL_DATE          AS finalDate,
    	            beb.FINYEAR             AS finyear,
    	            beb.FLAG_A              AS flagA,
    	            beb.FLAG_F              AS flagF,
    	            beb.GRANT_NO            AS grantNo,
    	            beb.GROUP_ID            AS groupId,
    	            beb.MAJORHD_CODE        AS majorhdCode,
    	            beb.MINORHD_CODE        AS minorhdCode,
    	            beb.OBJ_CODE            AS objCode,
    	            beb.PARENT_DDO_CODE     AS parentDdoCode,
    	            beb.REMARK_A            AS remarkA,
    	            beb.REMARK_F            AS remarkF,
    	            beb.REMARK_I            AS remarkI,
    	            beb.SUB_SUBOBJ_CODE     AS subSubobjCode,
    	            beb.SUBHD_CODE          AS subhdCode,
    	            beb.SUBMAJORHD_CODE     AS submajorhdCode,
    	            beb.SUBOBJ_CODE         AS subobjCode,
    	            beb.UPDATE_BY           AS updateBy,
    	            beb.UPDATE_DATE         AS updateDate,

    	            /* =====================================================
    	               BEAMS_SANCTIONS_2425
    	               ===================================================== */

    	            bs.BEMSEXPID              AS bemsExpId,
    	            bs.BANK_TRANSACTIONID     AS bankTransactionId,
    	            bs.BILL_DATE              AS sanctionBillDate,
    	            bs.BILL_NO                AS sanctionBillNo,
    	            bs.BILL_STATUS            AS billStatus,
    	            bs.BILL_TYPE              AS billType,
    	            bs.CHEQUE_DATE            AS chequeDate,
    	            bs.CHEQUE_NUMBER          AS chequeNumber,
    	            bs.CREATED_BY             AS createdBy,
    	            bs.ERROR_DESC             AS errorDesc,
    	            bs.FIN_YEAR               AS sanctionFinYear,
    	            bs.GEM_BILL_REF_NO        AS gemBillRefNo,
    	            bs.GEMS_BILL              AS gemsBill,
    	            bs.IDENTIFIER_COUNTER     AS identifierCounter,
    	            bs.IFDDATE                AS ifdDate,
    	            bs.IFDNUMBER              AS ifdNumber,
    	            bs.IS_GEM_BILL            AS isGemBill,
    	            bs.NPBDATE                AS npbDate,
    	            bs.PAYMENT_MODE           AS paymentMode,
    	            bs.PFMS_BILL_DATE         AS pfmsBillDate,
    	            bs.PFMS_BILL_NUMBER       AS pfmsBillNumber,
    	            bs.PFMSTOKEN_DATE         AS pfmsTokenDate,
    	            bs.PFMS_TOKEN_NUMBER      AS pfmsTokenNumber,
    	            bs.PFMSUNIQ_CODE           AS pfmsUniqCode,
    	            bs.PFMS_VOUCHER_DATE       AS pfmsVoucherDate,
    	            bs.PFMS_VOUCHER_NUMBER     AS pfmsVoucherNumber,
    	            bs.SANC_UNIQUE_IDENTIFIER  AS sancUniqueIdentifier,
    	            bs.SANCTION_AMOUNT         AS sanctionAmount,
    	            bs.SANCTION_AMOUNT_C       AS sanctionAmountC,
    	            bs.SANCTION_AMOUNT_I       AS sanctionAmountI,
    	            bs.SANCTIONDDOCODE         AS sanctionDdoCode,
    	            bs.SANCTION_DATE           AS sanctionDate,
    	            bs.SANCTION_NO             AS sanctionNo,
    	            bs.SANCTION_TYPE           AS sanctionType,
    	            bs.STATUS                  AS status,
    	            bs.STATUS_DELETE           AS statusDelete,
    	            bs.UPDATE_BY               AS sanctionUpdateBy,
    	            bs.UPDATE_DATE             AS sanctionUpdateDate,
    	            bs.VBCATEGORY              AS vbCategory,

    	            /* =====================================================
    	               BENEFICIALY_PAYMENT_2425
    	               ===================================================== */

    	            bp.ID                     AS paymentId,
    	            bp.BANK_ACCOUNT_NO        AS bankAccountNo,
    	            bp.BANK_TRANSACTIONID     AS paymentBankTransactionId,
    	            bp.BEMSID                 AS bemsId,
    	            bp.CHEQUE_DATE            AS paymentChequeDate,
    	            bp.CHEQUE_NUMBER          AS paymentChequeNumber,
    	            bp.DEL_MARK               AS delMark,
    	            bp.GROSS_AMOUNT           AS grossAmount,
    	            bp.GROSS_AMOUNT_C         AS grossAmountC,
    	            bp.GROSS_AMOUNT_I         AS grossAmountI,
    	            bp.IFSC_CODE              AS ifscCode,
    	            bp.INVOICE_NO             AS invoiceNo,
    	            bp.NET_AMOUNT             AS netAmount,
    	            bp.NET_AMOUNT_C           AS netAmountC,
    	            bp.NET_AMOUNT_I           AS netAmountI,
    	            bp.PFMSUNIQCODE           AS paymentPfmsUniqCode,
    	            bp.REMARKS                AS remarks,
    	            bp.TAXABLE_AMOUNT         AS taxableAmount,
    	            bp.TOT_DEDUCTION_AMOUNT   AS totDeductionAmount,
    	            bp.UPDATE_BY              AS paymentUpdateBy,
    	            bp.UPDATE_DATE            AS paymentUpdateDate,

    	            ROW_NUMBER() OVER (
    	                PARTITION BY beb.ID, bp.ID
    	                ORDER BY bs.SANCTION_DATE DESC
    	            ) AS sanction_rn

    	        FROM DEV_EGOV_DATA.BEAMS_EXP_BOOKING_2627_PROD beb

    	        JOIN DEV_EGOV_DATA.BEAMS_SANCTIONS_2627_PROD bs
    	            ON bs.BEMSEXPID = beb.EXP_CREATED_ID
    	           AND beb.BOOKINGTYPE = 'B'
    	           AND (
    	                bs.GEMS_BILL = 'N'
    	                OR bs.GEMS_BILL = 'NULL'
    	           )

    	         JOIN DEV_EGOV_DATA.BENEFICIALY_PAYMENT_2627_PROD bp   on
    	             bp.BEMSID = beb.EXP_CREATED_ID 

    	        WHERE beb.EXP_CREATED_ID > :lastId  

    	          AND NOT EXISTS (
    	              SELECT 1
    	              FROM DEV_EGOV_DATA.PFMS_GEMSDATA_2627_PROD gd
    	              WHERE gd.IBEMSID = beb.EXP_CREATED_ID
    	          )
    	    ) ranked

    	    WHERE ranked.sanction_rn = 1

    	    ORDER BY ranked.expCreatedId, ranked.id

    	    FETCH FIRST :batchSize ROWS ONLY
    	    
    	    """,
    	    nativeQuery = true)
    	List<PfmsExpenditureProjection> findPfmsBookingsBatch1(
    	        @Param("lastId") Long lastId,
    	        @Param("batchSize") int batchSize);
}
