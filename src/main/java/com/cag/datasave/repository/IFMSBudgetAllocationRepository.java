package com.cag.datasave.repository;

import java.util.Collection;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import com.cag.datasave.model.bio.IFMSBudgetAllocation;

@Repository
public interface IFMSBudgetAllocationRepository extends JpaRepository<IFMSBudgetAllocation, String>{
    @Query(value =
            "SELECT SEQ_BUDGET_ALLOC.NEXTVAL FROM DUAL",
            nativeQuery = true)
    Long getNextBudgetAllocationSequence();
    
    List<IFMSBudgetAllocation> findByAlloOuIdParentIsNull();
    List<IFMSBudgetAllocation> findByAlloFinIdAndAlloOuIdParentIsNull(Long alloFinId);
    List<IFMSBudgetAllocation> findByAlloOuIdParentIsNotNull();
    
    
    List<IFMSBudgetAllocation> findByAlloOuIdParentIn(Collection<String> parentDdoCodes);
    List<IFMSBudgetAllocation> findByAlloDdoNameIn(Collection<String> parentDdoCodes);

}
