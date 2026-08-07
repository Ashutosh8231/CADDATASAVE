package com.cag.datasave.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.cag.datasave.model.NonPfmsEsiBillProjection;
import com.cag.datasave.model.bio.BeamsExpBooking;

public interface BeamsExpBookingRepository extends JpaRepository<BeamsExpBooking, Long> {
    @Query(value = """
            SELECT *
FROM DEV_EGOV_DATA.Beams_exp_booking_06_08_2026 beb
WHERE beb.bookingtype in ('D')
  AND NOT EXISTS (
      SELECT 1
      FROM DEV_EGOV_DATA.Beams_Sanctions_06_08_2026 bs
      WHERE bs.BemsEXPID = beb.exp_created_id
  )
            """, nativeQuery = true)
        List<BeamsExpBooking> findUnmappedNonPfmsRefund();
    
    @Query(value = """
          SELECT beb.*
FROM dev_egov_data.Beams_exp_booking_2425 beb
WHERE beb.bookingtype IN ('B','R')
AND beb.chk_date IS NULL
  AND NOT EXISTS (
        SELECT 1
        FROM dev_egov_data.pfmsEISdata_2425 eisd
        WHERE eisd.IBEMS_ID = beb.exp_created_id
  )
  AND NOT EXISTS (
        SELECT 1
        FROM dev_egov_data.Beams_Sanctions_2425 bs
        WHERE bs.BemsEXPID = beb.exp_created_id
  ) and not EXISTS (
    SELECT 1
    FROM dev_egov_data.pfms_gemsdata_2425_1 gd
    WHERE gd.Ibems_Id = beb.exp_created_id
)

            """, nativeQuery = true)
       List<BeamsExpBooking> findUnmappedNonPfmsBookings();
    
    @Query(value = """
SELECT
    beb.GRANT_NO,
    beb.MAJORHD_CODE,
    beb.SUBMAJORHD_CODE,
    beb.MINORHD_CODE,
    beb.SUBHD_CODE,
    beb.DDO_CODE,
    beb.DETAILHD_CODE,
    beb.FINYEAR,
    beb.GROUP_ID,
    beb.BUDGET_CAT
FROM DEV_EGOV_DATA.Beams_exp_booking_2425 beb
JOIN DEV_EGOV_DATA.pfmsEISdata_2425 eisd
    ON eisd.Ibems_Id = beb.exp_created_id
  AND NOT EXISTS (
      SELECT 1
      FROM DEV_EGOV_DATA.Beams_Sanctions_2425 bs
      WHERE bs.BemsEXPID = beb.exp_created_id
  )
GROUP BY
    beb.GRANT_NO,
    beb.MAJORHD_CODE,
    beb.SUBMAJORHD_CODE,
    beb.MINORHD_CODE,
    beb.SUBHD_CODE,
    beb.DDO_CODE,
    beb.DETAILHD_CODE,
    beb.FINYEAR,
    beb.GROUP_ID,
    beb.BUDGET_CAT""", nativeQuery = true)
        List<BeamsExpBooking> findUnmappedNonPfmsEISBill();
    
    
    Optional<BeamsExpBooking> findByBillNo(String billNo);

    @Query(value = """
SELECT
beb.*,
eisd.
FROM DEV_EGOV_DATA.Beams_exp_booking_2425 beb
JOIN DEV_EGOV_DATA.pfmsEISdata_2425 eisd
ON eisd.Ibems_Id = beb.exp_created_id
WHERE NOT EXISTS (
SELECT 1
FROM DEV_EGOV_DATA.Beams_Sanctions_2425 bs
WHERE bs.BemsEXPID = beb.exp_created_id
)
AND beb.GRANT_NO = ?
AND beb.MAJORHD_CODE = ?
AND beb.SUBMAJORHD_CODE = ?
AND beb.MINORHD_CODE = ?
AND beb.SUBHD_CODE = ?
AND beb.DDO_CODE = ?
AND beb.DETAILHD_CODE = ?
AND beb.FINYEAR = ?
AND beb.GROUP_ID = ?
AND beb.BUDGET_CAT = ?

              """, nativeQuery = true)
         List<NonPfmsEsiBillProjection> findUnmappedNonPfmsEISBillFlat();

}
