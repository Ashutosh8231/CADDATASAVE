package com.cag.datasave.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.cag.datasave.model.bio.DdoOfficeMapping;

public interface DdoOfficeMappingRepository extends  JpaRepository<DdoOfficeMapping,Long>{
    Optional<DdoOfficeMapping> findByDdoCode(String ddoCode);
    @Query("SELECT d FROM DdoOfficeMapping d WHERE d.ddoCode IS NOT NULL")
    List<DdoOfficeMapping> findAllWithDdoCode();

    

}
