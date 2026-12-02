package com.cag.datasave.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.cag.datasave.model.bio.BeamsExpBooking;
import com.cag.datasave.model.bio.GemsMigrationProjection;

public interface GemsMigrationRepository extends JpaRepository<BeamsExpBooking, Long> {

	@Query(value = """
			SELECT
			    -- Beams_exp_booking
			    beb.ID                              AS id,
			    beb.finyear                         AS finyear,
			    beb.grant_no                        AS grantNo,
			    beb.majorhd_code                    AS majorhdCode,
			    beb.submajorhd_code                 AS submajorhdCode,
			    beb.minorhd_code                    AS minorhdCode,
			    beb.subhd_code                      AS subhdCode,
			    beb.detailhd_code                   AS detailhdCode,
			    beb.ddo_code                        AS ddoCode,
			    beb.group_id                        AS groupId,
			    beb.obj_code                        AS objCode,
			    beb.subobj_code                     AS subobjCode,
			    beb.sub_subobj_code                 AS subSubobjCode,
			    beb.bill_date                       AS bookingBillDate,
			    beb.bill_no                         AS bookingBillNo,
			    beb.bill_details                    AS billDetails,
			    beb.exp_I                           AS expI,
			    beb.remark_I                        AS remarkI,
			    beb.exp_A                           AS expA,
			    beb.remark_A                        AS remarkA,
			    beb.exp_F                           AS expF,
			    beb.remark_F                        AS remarkF,
			    beb.flag_A                          AS flagA,
			    beb.flag_F                          AS flagF,
			    beb.exp_created_id                  AS expCreatedId,
			    beb.final_date                      AS finalDate,
			    beb.update_date                     AS bookingUpdateDate,
			    beb.update_by                       AS bookingUpdateBy,
			    beb.Ac_head                         AS acHead,
			    beb.budget_cat                      AS budgetCat,
			    beb.parent_ddo_code                 AS parentDdoCode,
			    beb.bookingtype                     AS bookingtype,
			    beb.chk_date                        AS chkDate,
			    beb.chk_number                      AS chkNumber,
			    beb.beneficial                      AS beneficial,

			    -- Beams_Sanctions
    bs.BEMSEXPID                  AS bemsEXPID,
    bs.SANCTION_NO                AS sanctionNo,
    bs.SANCTION_DATE              AS sanctionDate,
    bs.SANCTION_AMOUNT            AS sanctionAmount,
    bs.CREATED_BY                 AS createdBy,
    bs.PAYMENT_MODE               AS paymentMode,
    bs.SANCTION_TYPE              AS sanctionType,
    bs.IFDNUMBER                  AS ifdNumber,
    bs.IFDDATE                    AS ifdDate,
    bs.BILL_STATUS                AS billStatus,
    bs.PFMSUNIQ_CODE              AS pfmsUniqCode,
    bs.SANCTIONDDOCODE            AS sanctionDDOCode,
    bs.FIN_YEAR                   AS sanctionFinYear,
    bs.BILL_NO                    AS sanctionBillNo,
    bs.BILL_DATE                  AS sanctionBillDate,
    bs.SANC_UNIQUE_IDENTIFIER     AS sancUniqueIdentifier,
    bs.ERROR_DESC                 AS errorDesc,
    bs.PFMS_BILL_NUMBER           AS pfmsBillNumber,
    bs.PFMS_TOKEN_NUMBER          AS pfmsTokenNumber,
    bs.PFMS_BILL_DATE             AS pfmsBillDate,
    bs.PFMSTOKEN_DATE            AS pfmsTokenDate,
    bs.PFMS_VOUCHER_NUMBER        AS pfmsVoucherNumber,
    bs.PFMS_VOUCHER_DATE          AS pfmsVoucherDate,
    bs.BANK_TRANSACTIONID         AS bankTransactionID,
    bs.CHEQUE_NUMBER              AS chequeNumber,
    bs.CHEQUE_DATE                AS chequeDate,
    bs.GEMS_BILL                  AS gemsBill,
    bs.SANCTION_AMOUNT_I          AS sanctionAmountI,
    bs.SANCTION_AMOUNT_C          AS sanctionAmountC,
    bs.UPDATE_DATE                AS sanctionUpdateDate,
    bs.UPDATE_BY                  AS sanctionUpdateBy,
    bs.VBCATEGORY                 AS vbCategory,
    bs.IDENTIFIER_COUNTER         AS identifierCounter,
    bs.STATUS                     AS status,
    bs.STATUS_DELETE              AS statusDelete,
    bs.BILL_TYPE                  AS billType,
    bs.NPBDATE                    AS npbDate,
    bs.IS_GEM_BILL                AS isGemBill,
    bs.GEM_BILL_REF_NO            AS gemBillRefNo

			FROM DEV_EGOV_DATA.Beams_exp_booking_2627_PROD beb
			JOIN DEV_EGOV_DATA.Beams_Sanctions_2627_PROD bs
			ON beb.exp_created_id = bs.BemsEXPID
			AND (bs.Gems_bill = 'Y') and beb.bookingtype ='B'
WHERE EXISTS (
    SELECT 1
    FROM dev_egov_data.pfms_gemsdata_2627_PROD gd
    WHERE gd.IbemsId = beb.exp_created_id
)

			""", nativeQuery = true)
			List<GemsMigrationProjection> getMigrationData();
}