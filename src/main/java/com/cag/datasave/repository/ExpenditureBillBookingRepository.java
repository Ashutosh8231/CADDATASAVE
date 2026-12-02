package com.cag.datasave.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.cag.datasave.model.bio.ExpenditureBillBooking;


@Repository
public interface ExpenditureBillBookingRepository
        extends JpaRepository<ExpenditureBillBooking, Long> {

 //   List<ExpenditureBillBooking> findByEmpId(String empId);

    List<ExpenditureBillBooking> findByWfoid(String wfoid);

//    Optional<ExpenditureBillBooking> findByEmpIdAndWfoid(
//            String empId, String wfoid);

    List<ExpenditureBillBooking> findByStatus(String status);

    Optional<ExpenditureBillBooking> findByBeamsId(String beamsId);
}
