package com.cag.datasave.model.bio;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import jakarta.persistence.*;
import java.util.Date;

@Entity
@Table(name = "AUGMS_EMPLOYEE_3300", schema = "AUGMENT_DATA")
public class EmployeeBio {

    @Id
    @Column(name = "EMPLOYEEID", nullable = false, length = 100)
    private String employeeId;

    @Column(name = "EMPLOYEENAME", length = 255)
    private String employeeName;

    @Column(name = "SUPERVISORID", length = 100)
    private String supervisorId;

    @Column(name = "OUID", length = 100)
    private String ouId;

    @Column(name = "GRADEID", length = 100)
    private String gradeId;

    @Column(name = "DESIGNATIONID", length = 100)
    private String designationId;

    @Column(name = "ISACTIVE", length = 1)
    private String isActive;

    @Column(name = "COMMENTS", length = 255)
    private String comments;

    @Column(name = "STATEID", length = 100)
    private String stateId;

    @Column(name = "CREATEDBY", length = 100)
    private String createdBy;

    @Column(name = "MODIFIEDBY", length = 100)
    private String modifiedBy;

    @Column(name = "SYSOBJECT", length = 100)
    private String sysObject;

    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "CREATEDON")
    private Date createdOn;

    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "MODIFIEDON")
    private Date modifiedOn;

    @Column(name = "SALUTATION_ID")
    private Long salutationId;

    @Column(name = "FIRST_NAME_EN", length = 100)
    private String firstNameEn;

    @Column(name = "MIDDLE_NAME_EN", length = 100)
    private String middleNameEn;

    @Column(name = "LAST_NAME_EN", length = 100)
    private String lastNameEn;

    @Column(name = "FIRST_NAME_HI", length = 100)
    private String firstNameHi;

    @Column(name = "MIDDLE_NAME_HI", length = 100)
    private String middleNameHi;

    @Column(name = "LAST_NAME_HI", length = 100)
    private String lastNameHi;

    @Temporal(TemporalType.DATE)
    @Column(name = "DOB")
    private Date dob;

    @Temporal(TemporalType.DATE)
    @Column(name = "DOJ_TO_GSI")
    private Date dojToGsi;

    @Temporal(TemporalType.DATE)
    @Column(name = "CONFIRMATION_DATE")
    private Date confirmationDate;

    @Temporal(TemporalType.DATE)
    @Column(name = "RETIREMENT_DATE")
    private Date retirementDate;

    @Column(name = "EMAIL_ID", length = 100)
    private String emailId;

    @Column(name = "BLOOD_GROUP_ID")
    private Long bloodGroupId;

    @Column(name = "IS_INDIAN", length = 10)
    private String isIndian;

    @Column(name = "CITIZENSHIP", length = 100)
    private String citizenship;

    @Column(name = "MOTHER_TONGUE_ID", length = 100)
    private String motherTongueId;

    @Column(name = "RELIGION_ID")
    private Long religionId;

    @Column(name = "HEIGHT_M", length = 100)
    private String heightM;

    @Column(name = "MARITAL_STATUS_ID")
    private Long maritalStatusId;

    @Column(name = "SEX_ID")
    private Long sexId;

    @Column(name = "DOMICILE_ID")
    private Long domicileId;

    @Column(name = "EMPLOYEE_STATUS_ID")
    private Long employeeStatusId;

    @Column(name = "IS_HANDICAPPED", length = 10)
    private String isHandicapped;

    @Column(name = "EMP_HANDICAPPED_FLAG", length = 100)
    private String empHandicappedFlag;

    @Column(name = "STREAM_ID")
    private Long streamId;

    @Column(name = "HINDI_LEVEL_ID")
    private Long hindiLevelId;

    @Column(name = "OFFICE_ORDER_NO", length = 50)
    private String officeOrderNo;

    @Temporal(TemporalType.DATE)
    @Column(name = "EMP_INCR_EFFECT_DATE")
    private Date empIncrEffectDate;

    @Temporal(TemporalType.DATE)
    @Column(name = "OFFICE_ORDER_DATE")
    private Date officeOrderDate;

    @Column(name = "EMPLOYEE_TYPE_ID")
    private Long employeeTypeId;

    @Temporal(TemporalType.DATE)
    @Column(name = "EMP_LAST_PROMOTION_DATE")
    private Date empLastPromotionDate;

    @Column(name = "ACP_FLAG", length = 5)
    private String acpFlag;

    @Column(name = "BASE_JOIN_LOCATION", length = 100)
    private String baseJoinLocation;

    @Column(name = "CASTE_ID")
    private Long casteId;

    @Column(name = "COLOUR_VISION", length = 100)
    private String colourVision;

    @Column(name = "IS_SELF_APPR_APPLICABLE", length = 10)
    private String isSelfApprApplicable;

    @Column(name = "CGHS_NO", length = 25)
    private String cghsNo;

    @Column(name = "PF_NUMBER", length = 100)
    private String pfNumber;

    @Column(name = "PAN_NUMBER", length = 100)
    private String panNumber;

    @Column(name = "UAN_NUMBER", length = 100)
    private String uanNumber;

    @Column(name = "AADHAAR_NO", length = 20)
    private String aadhaarNo;

    @Column(name = "APPOINTING_AUTHORITY")
    private Long appointingAuthority;

    @Column(name = "IS_EXSERVICE", length = 10)
    private String isExService;

    @Column(name = "FATHER_SALUTATION_ID")
    private Long fatherSalutationId;

    @Column(name = "FATHER_NAME", length = 100)
    private String fatherName;

    @Column(name = "MOTHER_SALUTATION_ID")
    private Long motherSalutationId;

    @Column(name = "MOTHER_NAME", length = 100)
    private String motherName;

    @Column(name = "OTHER_COUNTRY_NAME", length = 100)
    private String otherCountryName;

    @Column(name = "OTHER_CERTIFICATE_NUMBER", length = 100)
    private String otherCertificateNumber;

    @Temporal(TemporalType.DATE)
    @Column(name = "OTHER_CERTIFICATE_DATE")
    private Date otherCertificateDate;

    @Column(name = "HEIGHT_CM", length = 100)
    private String heightCm;

    @Temporal(TemporalType.DATE)
    @Column(name = "SEPARATION_DATE")
    private Date separationDate;

    @Temporal(TemporalType.DATE)
    @Column(name = "DATE_OF_GOVT_SRVC")
    private Date dateOfGovtService;

    @Temporal(TemporalType.DATE)
    @Column(name = "EXTENSION_DATE")
    private Date extensionDate;

    @Column(name = "IS_SINGLE_FATHER", length = 100)
    private String isSingleFather;
    
    @Column(name = "EMP_CODE", length = 100)
    private String empCode;
    
    @Column(name = "USER_FIRST_LOGIN", length = 50)
    private String userFirstLogin;

    @Column(name = "DISABILITY_TYPE", length = 255)
    private String disabilityType;

    @Temporal(TemporalType.DATE)
    @Column(name = "NEJ_ISSUE_APPOINTMENT_DATE")
    private Date nejIssueAppointmentDate;

    @Column(name = "HEIGHT_F", length = 100)
    private String heightF;

    @Column(name = "HEIGHT_IN", length = 100)
    private String heightIn;

    @Column(name = "EMP_MOBILENO", length = 100)
    private String empMobileNo;

    @Column(name = "MARITAL_STATUS", length = 50)
    private String maritalStatus;

    @Column(name = "EMP_ALTERNATENO", length = 100)
    private String empAlternateNo;

    @Column(name = "EHRMS_CODE", length = 250)
    private String ehrmsCode;

    @Column(name = "OFFICE_CODE", length = 250)
    private String officeCode;

    @Column(name = "VERIFY_BY_ORGANIZATION", length = 50)
    private String verifyByOrganization;

    @Column(name = "VERIFY_BY_EMPLOYEE", length = 50)
    private String verifyByEmployee;

    @Column(name = "OTHER_MOTHER_TONGUE", length = 255)
    private String otherMotherTongue;
    
    

	public String getUserFirstLogin() {
		return userFirstLogin;
	}

	public void setUserFirstLogin(String userFirstLogin) {
		this.userFirstLogin = userFirstLogin;
	}

	public String getDisabilityType() {
		return disabilityType;
	}

	public void setDisabilityType(String disabilityType) {
		this.disabilityType = disabilityType;
	}

	public Date getNejIssueAppointmentDate() {
		return nejIssueAppointmentDate;
	}

	public void setNejIssueAppointmentDate(Date nejIssueAppointmentDate) {
		this.nejIssueAppointmentDate = nejIssueAppointmentDate;
	}

	public String getHeightF() {
		return heightF;
	}

	public void setHeightF(String heightF) {
		this.heightF = heightF;
	}

	public String getHeightIn() {
		return heightIn;
	}

	public void setHeightIn(String heightIn) {
		this.heightIn = heightIn;
	}

	public String getEmpMobileNo() {
		return empMobileNo;
	}

	public void setEmpMobileNo(String empMobileNo) {
		this.empMobileNo = empMobileNo;
	}

	public String getMaritalStatus() {
		return maritalStatus;
	}

	public void setMaritalStatus(String maritalStatus) {
		this.maritalStatus = maritalStatus;
	}

	public String getEmpAlternateNo() {
		return empAlternateNo;
	}

	public void setEmpAlternateNo(String empAlternateNo) {
		this.empAlternateNo = empAlternateNo;
	}

	public String getEhrmsCode() {
		return ehrmsCode;
	}

	public void setEhrmsCode(String ehrmsCode) {
		this.ehrmsCode = ehrmsCode;
	}

	public String getOfficeCode() {
		return officeCode;
	}

	public void setOfficeCode(String officeCode) {
		this.officeCode = officeCode;
	}

	public String getVerifyByOrganization() {
		return verifyByOrganization;
	}

	public void setVerifyByOrganization(String verifyByOrganization) {
		this.verifyByOrganization = verifyByOrganization;
	}

	public String getVerifyByEmployee() {
		return verifyByEmployee;
	}

	public void setVerifyByEmployee(String verifyByEmployee) {
		this.verifyByEmployee = verifyByEmployee;
	}

	public String getOtherMotherTongue() {
		return otherMotherTongue;
	}

	public void setOtherMotherTongue(String otherMotherTongue) {
		this.otherMotherTongue = otherMotherTongue;
	}

	public String getEmployeeId() {
		return employeeId;
	}

	public void setEmployeeId(String employeeId) {
		this.employeeId = employeeId;
	}

	public String getEmployeeName() {
		return employeeName;
	}

	public void setEmployeeName(String employeeName) {
		this.employeeName = employeeName;
	}

	public String getSupervisorId() {
		return supervisorId;
	}

	public void setSupervisorId(String supervisorId) {
		this.supervisorId = supervisorId;
	}

	public String getOuId() {
		return ouId;
	}

	public void setOuId(String ouId) {
		this.ouId = ouId;
	}

	public String getGradeId() {
		return gradeId;
	}

	public void setGradeId(String gradeId) {
		this.gradeId = gradeId;
	}

	public String getDesignationId() {
		return designationId;
	}

	public void setDesignationId(String designationId) {
		this.designationId = designationId;
	}

	public String getIsActive() {
		return isActive;
	}

	public void setIsActive(String isActive) {
		this.isActive = isActive;
	}

	public String getComments() {
		return comments;
	}

	public void setComments(String comments) {
		this.comments = comments;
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

	public String getSysObject() {
		return sysObject;
	}

	public void setSysObject(String sysObject) {
		this.sysObject = sysObject;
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

	public Long getSalutationId() {
		return salutationId;
	}

	public void setSalutationId(Long salutationId) {
		this.salutationId = salutationId;
	}

	public String getFirstNameEn() {
		return firstNameEn;
	}

	public void setFirstNameEn(String firstNameEn) {
		this.firstNameEn = firstNameEn;
	}

	public String getMiddleNameEn() {
		return middleNameEn;
	}

	public void setMiddleNameEn(String middleNameEn) {
		this.middleNameEn = middleNameEn;
	}

	public String getLastNameEn() {
		return lastNameEn;
	}

	public void setLastNameEn(String lastNameEn) {
		this.lastNameEn = lastNameEn;
	}

	public String getFirstNameHi() {
		return firstNameHi;
	}

	public void setFirstNameHi(String firstNameHi) {
		this.firstNameHi = firstNameHi;
	}

	public String getMiddleNameHi() {
		return middleNameHi;
	}

	public void setMiddleNameHi(String middleNameHi) {
		this.middleNameHi = middleNameHi;
	}

	public String getLastNameHi() {
		return lastNameHi;
	}

	public void setLastNameHi(String lastNameHi) {
		this.lastNameHi = lastNameHi;
	}

	public Date getDob() {
		return dob;
	}

	public void setDob(Date dob) {
		this.dob = dob;
	}

	public Date getDojToGsi() {
		return dojToGsi;
	}

	public void setDojToGsi(Date dojToGsi) {
		this.dojToGsi = dojToGsi;
	}

	public Date getConfirmationDate() {
		return confirmationDate;
	}

	public void setConfirmationDate(Date confirmationDate) {
		this.confirmationDate = confirmationDate;
	}

	public Date getRetirementDate() {
		return retirementDate;
	}

	public void setRetirementDate(Date retirementDate) {
		this.retirementDate = retirementDate;
	}

	public String getEmailId() {
		return emailId;
	}

	public void setEmailId(String emailId) {
		this.emailId = emailId;
	}

	public Long getBloodGroupId() {
		return bloodGroupId;
	}

	public void setBloodGroupId(Long bloodGroupId) {
		this.bloodGroupId = bloodGroupId;
	}

	public String getIsIndian() {
		return isIndian;
	}

	public void setIsIndian(String isIndian) {
		this.isIndian = isIndian;
	}

	public String getCitizenship() {
		return citizenship;
	}

	public void setCitizenship(String citizenship) {
		this.citizenship = citizenship;
	}

	public String getMotherTongueId() {
		return motherTongueId;
	}

	public void setMotherTongueId(String motherTongueId) {
		this.motherTongueId = motherTongueId;
	}

	public Long getReligionId() {
		return religionId;
	}

	public void setReligionId(Long religionId) {
		this.religionId = religionId;
	}

	public String getHeightM() {
		return heightM;
	}

	public void setHeightM(String heightM) {
		this.heightM = heightM;
	}

	public Long getMaritalStatusId() {
		return maritalStatusId;
	}

	public void setMaritalStatusId(Long maritalStatusId) {
		this.maritalStatusId = maritalStatusId;
	}

	public Long getSexId() {
		return sexId;
	}

	public void setSexId(Long sexId) {
		this.sexId = sexId;
	}

	public Long getDomicileId() {
		return domicileId;
	}

	public void setDomicileId(Long domicileId) {
		this.domicileId = domicileId;
	}

	public Long getEmployeeStatusId() {
		return employeeStatusId;
	}

	public void setEmployeeStatusId(Long employeeStatusId) {
		this.employeeStatusId = employeeStatusId;
	}

	public String getIsHandicapped() {
		return isHandicapped;
	}

	public void setIsHandicapped(String isHandicapped) {
		this.isHandicapped = isHandicapped;
	}

	public String getEmpHandicappedFlag() {
		return empHandicappedFlag;
	}

	public void setEmpHandicappedFlag(String empHandicappedFlag) {
		this.empHandicappedFlag = empHandicappedFlag;
	}

	public Long getStreamId() {
		return streamId;
	}

	public void setStreamId(Long streamId) {
		this.streamId = streamId;
	}

	public Long getHindiLevelId() {
		return hindiLevelId;
	}

	public void setHindiLevelId(Long hindiLevelId) {
		this.hindiLevelId = hindiLevelId;
	}

	public String getOfficeOrderNo() {
		return officeOrderNo;
	}

	public void setOfficeOrderNo(String officeOrderNo) {
		this.officeOrderNo = officeOrderNo;
	}

	public Date getEmpIncrEffectDate() {
		return empIncrEffectDate;
	}

	public void setEmpIncrEffectDate(Date empIncrEffectDate) {
		this.empIncrEffectDate = empIncrEffectDate;
	}

	public Date getOfficeOrderDate() {
		return officeOrderDate;
	}

	public void setOfficeOrderDate(Date officeOrderDate) {
		this.officeOrderDate = officeOrderDate;
	}

	public Long getEmployeeTypeId() {
		return employeeTypeId;
	}

	public void setEmployeeTypeId(Long employeeTypeId) {
		this.employeeTypeId = employeeTypeId;
	}

	public Date getEmpLastPromotionDate() {
		return empLastPromotionDate;
	}

	public void setEmpLastPromotionDate(Date empLastPromotionDate) {
		this.empLastPromotionDate = empLastPromotionDate;
	}

	public String getAcpFlag() {
		return acpFlag;
	}

	public void setAcpFlag(String acpFlag) {
		this.acpFlag = acpFlag;
	}

	public String getBaseJoinLocation() {
		return baseJoinLocation;
	}

	public void setBaseJoinLocation(String baseJoinLocation) {
		this.baseJoinLocation = baseJoinLocation;
	}

	public Long getCasteId() {
		return casteId;
	}

	public void setCasteId(Long casteId) {
		this.casteId = casteId;
	}

	public String getColourVision() {
		return colourVision;
	}

	public void setColourVision(String colourVision) {
		this.colourVision = colourVision;
	}

	public String getIsSelfApprApplicable() {
		return isSelfApprApplicable;
	}

	public void setIsSelfApprApplicable(String isSelfApprApplicable) {
		this.isSelfApprApplicable = isSelfApprApplicable;
	}

	public String getCghsNo() {
		return cghsNo;
	}

	public void setCghsNo(String cghsNo) {
		this.cghsNo = cghsNo;
	}

	public String getPfNumber() {
		return pfNumber;
	}

	public void setPfNumber(String pfNumber) {
		this.pfNumber = pfNumber;
	}

	public String getPanNumber() {
		return panNumber;
	}

	public void setPanNumber(String panNumber) {
		this.panNumber = panNumber;
	}

	public String getUanNumber() {
		return uanNumber;
	}

	public void setUanNumber(String uanNumber) {
		this.uanNumber = uanNumber;
	}

	public String getAadhaarNo() {
		return aadhaarNo;
	}

	public void setAadhaarNo(String aadhaarNo) {
		this.aadhaarNo = aadhaarNo;
	}

	public Long getAppointingAuthority() {
		return appointingAuthority;
	}

	public void setAppointingAuthority(Long appointingAuthority) {
		this.appointingAuthority = appointingAuthority;
	}

	public String getIsExService() {
		return isExService;
	}

	public void setIsExService(String isExService) {
		this.isExService = isExService;
	}

	public Long getFatherSalutationId() {
		return fatherSalutationId;
	}

	public void setFatherSalutationId(Long fatherSalutationId) {
		this.fatherSalutationId = fatherSalutationId;
	}

	public String getFatherName() {
		return fatherName;
	}

	public void setFatherName(String fatherName) {
		this.fatherName = fatherName;
	}

	public Long getMotherSalutationId() {
		return motherSalutationId;
	}

	public void setMotherSalutationId(Long motherSalutationId) {
		this.motherSalutationId = motherSalutationId;
	}

	public String getMotherName() {
		return motherName;
	}

	public void setMotherName(String motherName) {
		this.motherName = motherName;
	}

	public String getOtherCountryName() {
		return otherCountryName;
	}

	public void setOtherCountryName(String otherCountryName) {
		this.otherCountryName = otherCountryName;
	}

	public String getOtherCertificateNumber() {
		return otherCertificateNumber;
	}

	public void setOtherCertificateNumber(String otherCertificateNumber) {
		this.otherCertificateNumber = otherCertificateNumber;
	}

	public Date getOtherCertificateDate() {
		return otherCertificateDate;
	}

	public void setOtherCertificateDate(Date otherCertificateDate) {
		this.otherCertificateDate = otherCertificateDate;
	}

	public String getHeightCm() {
		return heightCm;
	}

	public void setHeightCm(String heightCm) {
		this.heightCm = heightCm;
	}

	public Date getSeparationDate() {
		return separationDate;
	}

	public void setSeparationDate(Date separationDate) {
		this.separationDate = separationDate;
	}

	public Date getDateOfGovtService() {
		return dateOfGovtService;
	}

	public void setDateOfGovtService(Date dateOfGovtService) {
		this.dateOfGovtService = dateOfGovtService;
	}

	public Date getExtensionDate() {
		return extensionDate;
	}

	public void setExtensionDate(Date extensionDate) {
		this.extensionDate = extensionDate;
	}

	public String getIsSingleFather() {
		return isSingleFather;
	}

	public void setIsSingleFather(String isSingleFather) {
		this.isSingleFather = isSingleFather;
	}

	public String getEmpCode() {
		return empCode;
	}

	public void setEmpCode(String empCode) {
		this.empCode = empCode;
	}
    
    
}
