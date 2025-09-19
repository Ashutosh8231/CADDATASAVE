package com.cag.datasave.model.bio;

import jakarta.persistence.*;
import java.util.Date;

@Entity
@Table(name = "AUGMS_USER", schema = "AUGMENT_DATA")
public class AugumentUser {

    @Id 
    @Column(name = "USERID", length = 30, nullable = false)
    private String userId;

    @Column(name = "USERPASSWORD", length = 50)
    private String userPassword;

    @Column(name = "ALIASNAME", length = 100)
    private String aliasName;

    @Column(name = "ISACTIVE", length = 1)
    private String isActive = "Y";

    @Column(name = "USERHANDLE", length = 100)
    private String userHandle;

    @Column(name = "CATEGORYID", length = 100)
    private String categoryId = "";

    @Column(name = "COMMENTS", length = 255)
    private String comments;

    @Column(name = "OUID", length = 100)
    private String ouId = "PSPL";

    @Column(name = "SYSOBJECT", length = 1)
    private String sysObject = "N";

    @Column(name = "EMAILID", length = 500)
    private String emailId;

    @Column(name = "MOBILENO", length = 20)
    private String mobileNo;

    @Column(name = "COSTPERHOUR")
    private Double costPerHour;

    @Column(name = "USRBRKSTATUS", length = 1)
    private String usrBrkStatus = "N";

    @Column(name = "BREAKACTIVITYTIME")
    @Temporal(TemporalType.TIMESTAMP)
    private Date breakActivityTime;

    @Column(name = "LOGINSTATUS", length = 1)
    private String loginStatus = "N";

    @Column(name = "LOGINACTIVITYTIME")
    @Temporal(TemporalType.TIMESTAMP)
    private Date loginActivityTime;

    @Column(name = "PWDSINCE")
    @Temporal(TemporalType.TIMESTAMP)
    private Date pwdSince;

    @Column(name = "USERSTATUS", length = 30)
    private String userStatus = "ACTIVE";

    @Column(name = "STATEID", length = 100)
    private String stateId;

    @Column(name = "CREATEDBY", length = 100)
    private String createdBy = "";

    @Column(name = "CREATEDON")
    @Temporal(TemporalType.TIMESTAMP)
    private Date createdOn;

    @Column(name = "MODIFIEDBY", length = 100)
    private String modifiedBy;

    @Column(name = "MODIFIEDON")
    @Temporal(TemporalType.TIMESTAMP)
    private Date modifiedOn;

    @Column(name = "UUID", length = 100)
    private String uuid;

    @Column(name = "LOCALE", length = 50)
    private String locale;

	public String getUserId() {
		return userId;
	}

	public void setUserId(String userId) {
		this.userId = userId;
	}

	public String getUserPassword() {
		return userPassword;
	}

	public void setUserPassword(String userPassword) {
		this.userPassword = userPassword;
	}

	public String getAliasName() {
		return aliasName;
	}

	public void setAliasName(String aliasName) {
		this.aliasName = aliasName;
	}

	public String getIsActive() {
		return isActive;
	}

	public void setIsActive(String isActive) {
		this.isActive = isActive;
	}

	public String getUserHandle() {
		return userHandle;
	}

	public void setUserHandle(String userHandle) {
		this.userHandle = userHandle;
	}

	public String getCategoryId() {
		return categoryId;
	}

	public void setCategoryId(String categoryId) {
		this.categoryId = categoryId;
	}

	public String getComments() {
		return comments;
	}

	public void setComments(String comments) {
		this.comments = comments;
	}

	public String getOuId() {
		return ouId;
	}

	public void setOuId(String ouId) {
		this.ouId = ouId;
	}

	public String getSysObject() {
		return sysObject;
	}

	public void setSysObject(String sysObject) {
		this.sysObject = sysObject;
	}

	public String getEmailId() {
		return emailId;
	}

	public void setEmailId(String emailId) {
		this.emailId = emailId;
	}

	public String getMobileNo() {
		return mobileNo;
	}

	public void setMobileNo(String mobileNo) {
		this.mobileNo = mobileNo;
	}

	public Double getCostPerHour() {
		return costPerHour;
	}

	public void setCostPerHour(Double costPerHour) {
		this.costPerHour = costPerHour;
	}

	public String getUsrBrkStatus() {
		return usrBrkStatus;
	}

	public void setUsrBrkStatus(String usrBrkStatus) {
		this.usrBrkStatus = usrBrkStatus;
	}

	public Date getBreakActivityTime() {
		return breakActivityTime;
	}

	public void setBreakActivityTime(Date breakActivityTime) {
		this.breakActivityTime = breakActivityTime;
	}

	public String getLoginStatus() {
		return loginStatus;
	}

	public void setLoginStatus(String loginStatus) {
		this.loginStatus = loginStatus;
	}

	public Date getLoginActivityTime() {
		return loginActivityTime;
	}

	public void setLoginActivityTime(Date loginActivityTime) {
		this.loginActivityTime = loginActivityTime;
	}

	public Date getPwdSince() {
		return pwdSince;
	}

	public void setPwdSince(Date pwdSince) {
		this.pwdSince = pwdSince;
	}

	public String getUserStatus() {
		return userStatus;
	}

	public void setUserStatus(String userStatus) {
		this.userStatus = userStatus;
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

	public Date getCreatedOn() {
		return createdOn;
	}

	public void setCreatedOn(Date createdOn) {
		this.createdOn = createdOn;
	}

	public String getModifiedBy() {
		return modifiedBy;
	}

	public void setModifiedBy(String modifiedBy) {
		this.modifiedBy = modifiedBy;
	}

	public Date getModifiedOn() {
		return modifiedOn;
	}

	public void setModifiedOn(Date modifiedOn) {
		this.modifiedOn = modifiedOn;
	}

	public String getUuid() {
		return uuid;
	}

	public void setUuid(String uuid) {
		this.uuid = uuid;
	}

	public String getLocale() {
		return locale;
	}

	public void setLocale(String locale) {
		this.locale = locale;
	}
    
    
}
