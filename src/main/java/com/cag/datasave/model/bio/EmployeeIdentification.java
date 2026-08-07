package com.cag.datasave.model.bio;

import jakarta.persistence.*;
import java.util.Date;

@Entity
@Table(name = "TL_HRMS_SBOOK_EMP_IDNTFCTN_MISSING", schema = "DEV_EGOV_DATA")
public class EmployeeIdentification {

    @Id
    @Column(name = "SBEI_ID", nullable = false)
    private Long id;

    @Column(name = "SBEI_EMPLOYEEID", length = 100)
    private String employeeId;

    @Column(name = "SBEI_IDENTIFICATION_MARK", length = 250)
    private String identificationMark;

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getEmployeeId() {
		return employeeId;
	}

	public void setEmployeeId(String employeeId) {
		this.employeeId = employeeId;
	}

	public String getIdentificationMark() {
		return identificationMark;
	}

	public void setIdentificationMark(String identificationMark) {
		this.identificationMark = identificationMark;
	}
    
    
}
