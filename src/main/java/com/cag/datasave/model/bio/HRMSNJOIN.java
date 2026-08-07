package com.cag.datasave.model.bio;
import java.util.Date;

import jakarta.persistence.*;

@Entity
@Table(name = "TT_HRMS_NJOIN_3300", schema = "DEV_EGOV_DATA")
public class HRMSNJOIN {

    @Id
    @Column(name = "WFOID", length = 100)
    private String wfoId;

    @Column(name = "NEWJ_OFFER_NUMBER", length = 50)
    private String newjOfferNumber;

    @Temporal(TemporalType.DATE)
    @Column(name = "NEWJ_OFFER_DATE")
    private Date newjOfferDate;

    @Column(name = "NEWJ_STRM_ID")
    private Long newjStrmId;

    @Column(name = "NEWJ_SELA_ID")
    private Long newjSelaId;

    @Column(name = "NEWJ_CALENDARID", length = 50)
    private String newjCalendarId;

    @Column(name = "NEWJ_DESIGID", length = 20)
    private String newjDesigId;

    @Column(name = "NEWJ_RANK")
    private Long newjRank;

    @Column(name = "NEWJ_IS_ALL_INDIA_RANK", length = 50)
    private String newjIsAllIndiaRank;

    @Column(name = "NEWJ_OUID_RGN", length = 50)
    private String newjOuIdRgn;

    @Column(name = "NEWJ_SEX_ID")
    private Long newjSexId;

    @Column(name = "NEWJ_SALU_ID")
    private Long newjSaluId;

    @Column(name = "NEWJ_FIRST_NAME_EN", length = 50)
    private String newjFirstNameEn;

    @Column(name = "NEWJ_MIDDLE_NAME_EN", length = 50)
    private String newjMiddleNameEn;

    @Column(name = "NEWJ_LAST_NAME_EN", length = 50)
    private String newjLastNameEn;

    @Column(name = "NEWJ_SALU_FATHER_ID")
    private Long newjSaluFatherId;

    @Column(name = "NEWJ_FATHER_NAME", length = 50)
    private String newjFatherName;

    @Column(name = "NEWJ_SALU_MOTHER_ID")
    private Long newjSaluMotherId;

    @Column(name = "NEWJ_MOTHER_NAME", length = 50)
    private String newjMotherName;

    @Column(name = "NEWJ_EMAIL_ID", length = 50)
    private String newjEmailId;

    @Column(name = "NEWJ_CONTACT_NO", length = 50)
    private String newjContactNo;

    @Temporal(TemporalType.DATE)
    @Column(name = "NEWJ_JOINING_FROM_DATE")
    private Date newjJoiningFromDate;

    @Temporal(TemporalType.DATE)
    @Column(name = "NEWJ_JOINING_TO_DATE")
    private Date newjJoiningToDate;

    @Temporal(TemporalType.DATE)
    @Column(name = "NEWJ_JOINING_EXT_DATE")
    private Date newjJoiningExtDate;

    @Column(name = "NEWJ_OUID_OFC", length = 50)
    private String newjOuIdOfc;

    @Column(name = "NEWJ_EMPLOYEEID", length = 255)
    private String newjEmployeeId;

    @Column(name = "NEWJ_FIRST_NAME_HI", length = 100)
    private String newjFirstNameHi;

    @Column(name = "NEWJ_MIDDLE_NAME_HI", length = 50)
    private String newjMiddleNameHi;

    @Column(name = "NEWJ_LAST_NAME_HI", length = 100)
    private String newjLastNameHi;

    @Column(name = "NEWJ_ALTER_CONTACT_NO")
    private Long newjAlterContactNo;

    @Column(name = "NEWJ_ROLLNO")
    private Long newjRollNo;

    @Column(name = "NEWJ_CATEGORY")
    private Long newjCategory;

    @Column(name = "NEWJ_DA_CAPTION", length = 200)
    private String newjDaCaption;

    @Column(name = "NEWJ_DA_OFFERLETTER_URL", length = 200)
    private String newjDaOfferLetterUrl;

    @Column(name = "NEWJ_SIC_CAPTION", length = 200)
    private String newjSicCaption;

    @Column(name = "NEWJ_SIC_OFFERLETTER_URL", length = 200)
    private String newjSicOfferLetterUrl;

    @Column(name = "FORMTYPE", length = 100)
    private String formType;

    @Column(name = "LOCATIONID", length = 100)
    private String locationId;

    @Column(name = "NEWJ_OM_NO", length = 100)
    private String newjOmNo;

    @Column(name = "NEWJ_NOTIFICATION_NO", length = 100)
    private String newjNotificationNo;

    @Temporal(TemporalType.DATE)
    @Column(name = "NEWJ_NOTIFICATION_NO_DATE")
    private Date newjNotificationNoDate;

    @Temporal(TemporalType.DATE)
    @Column(name = "NEWJ_OM_NO_DATE")
    private Date newjOmNoDate;

    @Column(name = "PWBD_OTHERS", length = 255)
    private String pwbdOthers;

    @Column(name = "CATEGORY_OTHERS", length = 255)
    private String categoryOthers;

    @Column(name = "CST_ID_SUB", length = 255)
    private String cstIdSub;

    @Column(name = "SUBCATEGORY_OTHERS", length = 255)
    private String subCategoryOthers;

    @Column(name = "CST_ID_PWBD", length = 255)
    private String cstIdPwbd;

    @Column(name = "PWBD_LIST_OTHERS", length = 255)
    private String pwbdListOthers;

    @Column(name = "SELECTION_AUTHORITY_OTHERS", length = 200)
    private String selectionAuthorityOthers;

	public String getWfoId() {
		return wfoId;
	}

	public void setWfoId(String wfoId) {
		this.wfoId = wfoId;
	}

	public String getNewjOfferNumber() {
		return newjOfferNumber;
	}

	public void setNewjOfferNumber(String newjOfferNumber) {
		this.newjOfferNumber = newjOfferNumber;
	}

	public Date getNewjOfferDate() {
		return newjOfferDate;
	}

	public void setNewjOfferDate(Date newjOfferDate) {
		this.newjOfferDate = newjOfferDate;
	}

	public Long getNewjStrmId() {
		return newjStrmId;
	}

	public void setNewjStrmId(Long newjStrmId) {
		this.newjStrmId = newjStrmId;
	}

	public Long getNewjSelaId() {
		return newjSelaId;
	}

	public void setNewjSelaId(Long newjSelaId) {
		this.newjSelaId = newjSelaId;
	}

	public String getNewjCalendarId() {
		return newjCalendarId;
	}

	public void setNewjCalendarId(String newjCalendarId) {
		this.newjCalendarId = newjCalendarId;
	}

	public String getNewjDesigId() {
		return newjDesigId;
	}

	public void setNewjDesigId(String newjDesigId) {
		this.newjDesigId = newjDesigId;
	}

	public Long getNewjRank() {
		return newjRank;
	}

	public void setNewjRank(Long newjRank) {
		this.newjRank = newjRank;
	}

	public String getNewjIsAllIndiaRank() {
		return newjIsAllIndiaRank;
	}

	public void setNewjIsAllIndiaRank(String newjIsAllIndiaRank) {
		this.newjIsAllIndiaRank = newjIsAllIndiaRank;
	}

	public String getNewjOuIdRgn() {
		return newjOuIdRgn;
	}

	public void setNewjOuIdRgn(String newjOuIdRgn) {
		this.newjOuIdRgn = newjOuIdRgn;
	}

	public Long getNewjSexId() {
		return newjSexId;
	}

	public void setNewjSexId(Long newjSexId) {
		this.newjSexId = newjSexId;
	}

	public Long getNewjSaluId() {
		return newjSaluId;
	}

	public void setNewjSaluId(Long newjSaluId) {
		this.newjSaluId = newjSaluId;
	}

	public String getNewjFirstNameEn() {
		return newjFirstNameEn;
	}

	public void setNewjFirstNameEn(String newjFirstNameEn) {
		this.newjFirstNameEn = newjFirstNameEn;
	}

	public String getNewjMiddleNameEn() {
		return newjMiddleNameEn;
	}

	public void setNewjMiddleNameEn(String newjMiddleNameEn) {
		this.newjMiddleNameEn = newjMiddleNameEn;
	}

	public String getNewjLastNameEn() {
		return newjLastNameEn;
	}

	public void setNewjLastNameEn(String newjLastNameEn) {
		this.newjLastNameEn = newjLastNameEn;
	}

	public Long getNewjSaluFatherId() {
		return newjSaluFatherId;
	}

	public void setNewjSaluFatherId(Long newjSaluFatherId) {
		this.newjSaluFatherId = newjSaluFatherId;
	}

	public String getNewjFatherName() {
		return newjFatherName;
	}

	public void setNewjFatherName(String newjFatherName) {
		this.newjFatherName = newjFatherName;
	}

	public Long getNewjSaluMotherId() {
		return newjSaluMotherId;
	}

	public void setNewjSaluMotherId(Long newjSaluMotherId) {
		this.newjSaluMotherId = newjSaluMotherId;
	}

	public String getNewjMotherName() {
		return newjMotherName;
	}

	public void setNewjMotherName(String newjMotherName) {
		this.newjMotherName = newjMotherName;
	}

	public String getNewjEmailId() {
		return newjEmailId;
	}

	public void setNewjEmailId(String newjEmailId) {
		this.newjEmailId = newjEmailId;
	}

	public String getNewjContactNo() {
		return newjContactNo;
	}

	public void setNewjContactNo(String newjContactNo) {
		this.newjContactNo = newjContactNo;
	}

	public Date getNewjJoiningFromDate() {
		return newjJoiningFromDate;
	}

	public void setNewjJoiningFromDate(Date newjJoiningFromDate) {
		this.newjJoiningFromDate = newjJoiningFromDate;
	}

	public Date getNewjJoiningToDate() {
		return newjJoiningToDate;
	}

	public void setNewjJoiningToDate(Date newjJoiningToDate) {
		this.newjJoiningToDate = newjJoiningToDate;
	}

	public Date getNewjJoiningExtDate() {
		return newjJoiningExtDate;
	}

	public void setNewjJoiningExtDate(Date newjJoiningExtDate) {
		this.newjJoiningExtDate = newjJoiningExtDate;
	}

	public String getNewjOuIdOfc() {
		return newjOuIdOfc;
	}

	public void setNewjOuIdOfc(String newjOuIdOfc) {
		this.newjOuIdOfc = newjOuIdOfc;
	}

	public String getNewjEmployeeId() {
		return newjEmployeeId;
	}

	public void setNewjEmployeeId(String newjEmployeeId) {
		this.newjEmployeeId = newjEmployeeId;
	}

	public String getNewjFirstNameHi() {
		return newjFirstNameHi;
	}

	public void setNewjFirstNameHi(String newjFirstNameHi) {
		this.newjFirstNameHi = newjFirstNameHi;
	}

	public String getNewjMiddleNameHi() {
		return newjMiddleNameHi;
	}

	public void setNewjMiddleNameHi(String newjMiddleNameHi) {
		this.newjMiddleNameHi = newjMiddleNameHi;
	}

	public String getNewjLastNameHi() {
		return newjLastNameHi;
	}

	public void setNewjLastNameHi(String newjLastNameHi) {
		this.newjLastNameHi = newjLastNameHi;
	}

	public Long getNewjAlterContactNo() {
		return newjAlterContactNo;
	}

	public void setNewjAlterContactNo(Long newjAlterContactNo) {
		this.newjAlterContactNo = newjAlterContactNo;
	}

	public Long getNewjRollNo() {
		return newjRollNo;
	}

	public void setNewjRollNo(Long newjRollNo) {
		this.newjRollNo = newjRollNo;
	}

	public Long getNewjCategory() {
		return newjCategory;
	}

	public void setNewjCategory(Long newjCategory) {
		this.newjCategory = newjCategory;
	}

	public String getNewjDaCaption() {
		return newjDaCaption;
	}

	public void setNewjDaCaption(String newjDaCaption) {
		this.newjDaCaption = newjDaCaption;
	}

	public String getNewjDaOfferLetterUrl() {
		return newjDaOfferLetterUrl;
	}

	public void setNewjDaOfferLetterUrl(String newjDaOfferLetterUrl) {
		this.newjDaOfferLetterUrl = newjDaOfferLetterUrl;
	}

	public String getNewjSicCaption() {
		return newjSicCaption;
	}

	public void setNewjSicCaption(String newjSicCaption) {
		this.newjSicCaption = newjSicCaption;
	}

	public String getNewjSicOfferLetterUrl() {
		return newjSicOfferLetterUrl;
	}

	public void setNewjSicOfferLetterUrl(String newjSicOfferLetterUrl) {
		this.newjSicOfferLetterUrl = newjSicOfferLetterUrl;
	}

	public String getFormType() {
		return formType;
	}

	public void setFormType(String formType) {
		this.formType = formType;
	}

	public String getLocationId() {
		return locationId;
	}

	public void setLocationId(String locationId) {
		this.locationId = locationId;
	}

	public String getNewjOmNo() {
		return newjOmNo;
	}

	public void setNewjOmNo(String newjOmNo) {
		this.newjOmNo = newjOmNo;
	}

	public String getNewjNotificationNo() {
		return newjNotificationNo;
	}

	public void setNewjNotificationNo(String newjNotificationNo) {
		this.newjNotificationNo = newjNotificationNo;
	}

	public Date getNewjNotificationNoDate() {
		return newjNotificationNoDate;
	}

	public void setNewjNotificationNoDate(Date newjNotificationNoDate) {
		this.newjNotificationNoDate = newjNotificationNoDate;
	}

	public Date getNewjOmNoDate() {
		return newjOmNoDate;
	}

	public void setNewjOmNoDate(Date newjOmNoDate) {
		this.newjOmNoDate = newjOmNoDate;
	}

	public String getPwbdOthers() {
		return pwbdOthers;
	}

	public void setPwbdOthers(String pwbdOthers) {
		this.pwbdOthers = pwbdOthers;
	}

	public String getCategoryOthers() {
		return categoryOthers;
	}

	public void setCategoryOthers(String categoryOthers) {
		this.categoryOthers = categoryOthers;
	}

	public String getCstIdSub() {
		return cstIdSub;
	}

	public void setCstIdSub(String cstIdSub) {
		this.cstIdSub = cstIdSub;
	}

	public String getSubCategoryOthers() {
		return subCategoryOthers;
	}

	public void setSubCategoryOthers(String subCategoryOthers) {
		this.subCategoryOthers = subCategoryOthers;
	}

	public String getCstIdPwbd() {
		return cstIdPwbd;
	}

	public void setCstIdPwbd(String cstIdPwbd) {
		this.cstIdPwbd = cstIdPwbd;
	}

	public String getPwbdListOthers() {
		return pwbdListOthers;
	}

	public void setPwbdListOthers(String pwbdListOthers) {
		this.pwbdListOthers = pwbdListOthers;
	}

	public String getSelectionAuthorityOthers() {
		return selectionAuthorityOthers;
	}

	public void setSelectionAuthorityOthers(String selectionAuthorityOthers) {
		this.selectionAuthorityOthers = selectionAuthorityOthers;
	}
    
    
}