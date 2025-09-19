package com.cag.datasave.model.bio;
import jakarta.persistence.*;
import java.util.Date;

@Entity
@Table(name = "TL_HRMS_LANGUAGE", schema = "DEV_EGOV_DATA")
public class LanguageBio {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "LANG_ID")
    private Long langId;

    @Column(name = "EMPLOYEEID", nullable = false, length = 100)
    private String employeeId;

    @Column(name = "LANGUAGE_KNOWN", length = 100)
    private String languageKnown;

    @Column(name = "READ_LEVEL")
    private Integer readLevel;   // stores 289, 290 etc.

    @Column(name = "SPEAK_LEVEL")
    private Integer speakLevel;

    @Column(name = "WRITE_LEVEL")
    private Integer writeLevel;

    // Audit columns
    @Column(name = "START_DATE")
    private Date startDate;

    @Column(name = "END_DATE")
    private Date endDate;

    @Column(name = "STATEID", length = 50)
    private String stateId;

    @Column(name = "CREATEDBY", length = 100)
    private String createdBy;

    @Column(name = "MODIFIEDBY", length = 100)
    private String modifiedBy;

    @Column(name = "CREATEDON")
    private Date createdOn;

    @Column(name = "MODIFIEDON")
    private Date modifiedOn;

	public Long getLangId() {
		return langId;
	}

	public void setLangId(Long langId) {
		this.langId = langId;
	}

	public String getEmployeeId() {
		return employeeId;
	}

	public void setEmployeeId(String employeeId) {
		this.employeeId = employeeId;
	}

	public String getLanguageKnown() {
		return languageKnown;
	}

	public void setLanguageKnown(String languageKnown) {
		this.languageKnown = languageKnown;
	}

	public Integer getReadLevel() {
		return readLevel;
	}

	public void setReadLevel(Integer readLevel) {
		this.readLevel = readLevel;
	}

	public Integer getSpeakLevel() {
		return speakLevel;
	}

	public void setSpeakLevel(Integer speakLevel) {
		this.speakLevel = speakLevel;
	}

	public Integer getWriteLevel() {
		return writeLevel;
	}

	public void setWriteLevel(Integer writeLevel) {
		this.writeLevel = writeLevel;
	}

	public Date getStartDate() {
		return startDate;
	}

	public void setStartDate(Date startDate) {
		this.startDate = startDate;
	}

	public Date getEndDate() {
		return endDate;
	}

	public void setEndDate(Date endDate) {
		this.endDate = endDate;
	}

	public String getStateId() {
		return stateId;
	}

	public void setStateId(String stateId) {
		this.stateId = stateId;
	}

	public String getCreatedBy() {
		return createdBy;
	}

	public void setCreatedBy(String createdBy) {
		this.createdBy = createdBy;
	}

	public String getModifiedBy() {
		return modifiedBy;
	}

	public void setModifiedBy(String modifiedBy) {
		this.modifiedBy = modifiedBy;
	}

	public Date getCreatedOn() {
		return createdOn;
	}

	public void setCreatedOn(Date createdOn) {
		this.createdOn = createdOn;
	}

	public Date getModifiedOn() {
		return modifiedOn;
	}

	public void setModifiedOn(Date modifiedOn) {
		this.modifiedOn = modifiedOn;
	}
    
    
}