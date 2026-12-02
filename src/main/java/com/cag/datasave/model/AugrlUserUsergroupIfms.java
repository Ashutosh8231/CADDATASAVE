package com.cag.datasave.model;


import java.util.Date;

import jakarta.persistence.*;



@Entity
@Table(name = "AUGRL_USER_USERGROUP_IFMS", schema = "DEV_EGOV")
public class AugrlUserUsergroupIfms {

    @Id
    @Column(name = "USERID", nullable = false, length = 100)
    private String userId;

    @Column(name = "USERGROUPID", nullable = false, length = 100)
    private String userGroupId;

    @Column(name = "STATEID", length = 100)
    private String stateId;

    @Column(name = "CREATEDBY", nullable = false, length = 100)
    private String createdBy = "A";

    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "CREATEDON")
    private Date createdOn;

    @Column(name = "USER_OUID", nullable = false, length = 20)
    private String userOuid;

    @Column(name = "IS_BASEOU", length = 3)
    private String isBaseOu = "N";

    @Column(name = "MISSION_ID")
    private Long missionId;

    @Temporal(TemporalType.DATE)
    @Column(name = "START_DATE", nullable = false)
    private Date startDate;

    @Temporal(TemporalType.DATE)
    @Column(name = "END_DATE")
    private Date endDate;

    @Column(name = "STATUS", nullable = false, length = 100)
    private String status;

    public AugrlUserUsergroupIfms() {
    }

    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public String getUserGroupId() {
        return userGroupId;
    }

    public void setUserGroupId(String userGroupId) {
        this.userGroupId = userGroupId;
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

    public String getUserOuid() {
        return userOuid;
    }

    public void setUserOuid(String userOuid) {
        this.userOuid = userOuid;
    }

    public String getIsBaseOu() {
        return isBaseOu;
    }

    public void setIsBaseOu(String isBaseOu) {
        this.isBaseOu = isBaseOu;
    }

    public Long getMissionId() {
        return missionId;
    }

    public void setMissionId(Long missionId) {
        this.missionId = missionId;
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

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}