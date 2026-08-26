package com.cag.datasave.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.cag.datasave.model.bio.BeneficialyPayment;

@Repository
public interface BeneficialyPaymentRepository extends JpaRepository<BeneficialyPayment, Integer> {
//
//    List<BeneficialyPayment> findByBemsID(Integer bemsID);
//
//    List<BeneficialyPayment> findByBemsIDIn(List<Integer> bemsIDs);

}