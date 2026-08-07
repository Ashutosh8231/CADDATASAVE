package com.cag.datasave.model.bio;
import jakarta.persistence.*;

@Entity
@Table(name = "TT_HRMS_SBOOK_3300", schema = "DEV_EGOV_DATA")
public class HRMSSBOOK {

    @Id
    @Column(name = "WFOID", nullable = false, length = 100)
    private String wfoid;

    @Column(name = "SBK_EMPLOYEE_ID", length = 100)
    private String employeeId;

    @Column(name = "SBK_NEW_JOINING_ID", length = 100)
    private String newJoiningId;

    @Column(name = "SBK_JUSTIFICTION", length = 200)
    private String justification;

	public String getWfoid() {
		return wfoid;
	}

	public void setWfoid(String wfoid) {
		this.wfoid = wfoid;
	}

	public String getEmployeeId() {
		return employeeId;
	}

	public void setEmployeeId(String employeeId) {
		this.employeeId = employeeId;
	}

	public String getNewJoiningId() {
		return newJoiningId;
	}

	public void setNewJoiningId(String newJoiningId) {
		this.newJoiningId = newJoiningId;
	}

	public String getJustification() {
		return justification;
	}

	public void setJustification(String justification) {
		this.justification = justification;
	}

    
}