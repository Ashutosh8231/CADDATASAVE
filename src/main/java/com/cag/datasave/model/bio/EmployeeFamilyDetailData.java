package com.cag.datasave.model.bio;

import java.util.Date;

import jakarta.persistence.*;

@Entity
@Table(name = "TL_HRMS_SBOOK_EMP_FAMILY_DTL_101", schema = "DEV_EGOV_DATA")
public class EmployeeFamilyDetailData {

    @Id
    @Column(name = "SEFD_ID", nullable = false)
    private Long id;

    @Column(name = "SEFD_EMPLOYEEID")
    private String employeeId;

    @Column(name = "SEFD_MEMBER_NAME")
    private String memberName;

    @Column(name = "SEFD_SEX_ID")
    private Long sexId;

    @Column(name = "SEFD_IS_MINOR")
    private String isMinor;

    @Temporal(TemporalType.DATE)
    @Column(name = "SEFD_DOB")
    private Date dob;

    @Column(name = "SEFD_RELT_ID")
    private Long relationId;

    @Column(name = "SEFD_ADDRESS", length = 500)
    private String address;

    @Column(name = "SEFD_IDNTFCTN_MARK")
    private String identificationMark;

    @Temporal(TemporalType.DATE)
    @Column(name = "SEFD_RLTNSHIP_FROM_DATE")
    private Date relationshipFromDate;

    @Temporal(TemporalType.DATE)
    @Column(name = "SEFD_RLTNSHIP_TO_DATE")
    private Date relationshipToDate;

    @Column(name = "SEFD_GUARDIAN_NAME")
    private String guardianName;

    @Column(name = "SEFD_MARITAL_STATUS")
    private Long maritalStatus;

    @Column(name = "SEFD_ATCH_CAPTION")
    private String attachmentCaption;

    @Column(name = "SEFD_ATCH_URL")
    private String attachmentUrl;

    @Column(name = "WFOID")
    private String wfoId;

    @Column(name = "FAMILY_REMARK")
    private String familyRemark;
    
    @Column(name = "DEPENDENT")
    private String dependent;
    @Column(name = "OCCUPATION")
    private String occupation;
    @Column(name = "MEMBER_TYPE")
    private String memberType;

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

	public String getMemberName() {
		return memberName;
	}

	public void setMemberName(String memberName) {
		this.memberName = memberName;
	}

	public Long getSexId() {
		return sexId;
	}

	public void setSexId(Long sexId) {
		this.sexId = sexId;
	}

	public String getIsMinor() {
		return isMinor;
	}

	public void setIsMinor(String isMinor) {
		this.isMinor = isMinor;
	}

	public Date getDob() {
		return dob;
	}

	public void setDob(Date dob) {
		this.dob = dob;
	}

	public Long getRelationId() {
		return relationId;
	}

	public void setRelationId(Long relationId) {
		this.relationId = relationId;
	}

	public String getAddress() {
		return address;
	}

	public void setAddress(String address) {
		this.address = address;
	}

	public String getIdentificationMark() {
		return identificationMark;
	}

	public void setIdentificationMark(String identificationMark) {
		this.identificationMark = identificationMark;
	}

	public Date getRelationshipFromDate() {
		return relationshipFromDate;
	}

	public void setRelationshipFromDate(Date relationshipFromDate) {
		this.relationshipFromDate = relationshipFromDate;
	}

	public Date getRelationshipToDate() {
		return relationshipToDate;
	}

	public void setRelationshipToDate(Date relationshipToDate) {
		this.relationshipToDate = relationshipToDate;
	}

	public String getGuardianName() {
		return guardianName;
	}

	public void setGuardianName(String guardianName) {
		this.guardianName = guardianName;
	}

	public Long getMaritalStatus() {
		return maritalStatus;
	}

	public void setMaritalStatus(Long maritalStatus) {
		this.maritalStatus = maritalStatus;
	}

	public String getAttachmentCaption() {
		return attachmentCaption;
	}

	public void setAttachmentCaption(String attachmentCaption) {
		this.attachmentCaption = attachmentCaption;
	}

	public String getAttachmentUrl() {
		return attachmentUrl;
	}

	public void setAttachmentUrl(String attachmentUrl) {
		this.attachmentUrl = attachmentUrl;
	}

	public String getWfoId() {
		return wfoId;
	}

	public void setWfoId(String wfoId) {
		this.wfoId = wfoId;
	}

	public String getFamilyRemark() {
		return familyRemark;
	}

	public void setFamilyRemark(String familyRemark) {
		this.familyRemark = familyRemark;
	}

	public String getDependent() {
		return dependent;
	}

	public void setDependent(String dependent) {
		this.dependent = dependent;
	}

	public String getOccupation() {
		return occupation;
	}

	public void setOccupation(String occupation) {
		this.occupation = occupation;
	}

	public String getMemberType() {
		return memberType;
	}

	public void setMemberType(String memberType) {
		this.memberType = memberType;
	}
    
    
}