package com.cag.datasave.model.bio;

import jakarta.persistence.*;
import java.util.Date;
@Entity
@Table(name = "AUGTX_WFO_28_07_2026", schema = "AUGMENT_DATA")
public class AugtxWfo {

    @Id
    @Column(name = "WFOID", nullable = false, length = 100)
    private String wfoId;

    @Column(name = "GROUPID", nullable = false, length = 100)
    private String groupId;

    @Column(name = "PROCESSID", nullable = false, length = 100)
    private String processId;

    @Column(name = "PROCESSVERSION", nullable = false)
    private Integer processVersion;

    @Column(name = "BODEFNID", nullable = false, length = 100)
    private String boDefnId;

    @Column(name = "BOVERSION", nullable = false)
    private Integer boVersion;

    @Column(name = "STATEID", length = 100)
    private String stateId;

    @Column(name = "STATENAME", length = 255)
    private String stateName;

    @Column(name = "ACTIVITYSTATUS", length = 10)
    private String activityStatus;

    @Column(name = "ACTIVITYID", length = 100)
    private String activityId;

    @Column(name = "ACTIVITYNAME", length = 255)
    private String activityName;

    @Column(name = "CREATEDBY", length = 255)
    private String createdBy;

    @Column(name = "OWNERID", length = 100)
    private String ownerId;

    @Column(name = "ISCLOSED", length = 1)
    private String isClosed;

    @Column(name = "TOBEROUTEDTO", length = 255)
    private String toBeRoutedTo;

    @Column(name = "PARENTID", length = 100)
    private String parentId;

    @Column(name = "LASTTOUCHEDBY", length = 100)
    private String lastTouchedBy;

    @Column(name = "LASTACTIVITYPERFORMEDBY", length = 100)
    private String lastActivityPerformedBy;

    @Column(name = "CURRENTESCLVL")
    private Integer currentEscLevel;

    @Column(name = "ACTUALESCLVL")
    private Integer actualEscLevel;

    @Column(name = "DOCLINKURL", length = 500)
    private String docLinkUrl;

    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "CREATIONTIME")
    private Date creationTime;

    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "ENDOFLIFETIME")
    private Date endOfLifeTime;

    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "NEXTESCALATIONDATE")
    private Date nextEscalationDate;

    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "ROUTEDATE")
    private Date routeDate;

    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "TATBURSTTIME")
    private Date tatBurstTime;

    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "TATENDTIME")
    private Date tatEndTime;

    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "TATSTARTTIME")
    private Date tatStartTime;

    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "UPDATETIME")
    private Date updateTime;

    @Column(name = "PAGEFROM")
    private Integer pageFrom;

    @Column(name = "PAGETO")
    private Integer pageTo;

	public String getWfoId() {
		return wfoId;
	}

	public void setWfoId(String wfoId) {
		this.wfoId = wfoId;
	}

	public String getGroupId() {
		return groupId;
	}

	public void setGroupId(String groupId) {
		this.groupId = groupId;
	}

	public String getProcessId() {
		return processId;
	}

	public void setProcessId(String processId) {
		this.processId = processId;
	}

	public Integer getProcessVersion() {
		return processVersion;
	}

	public void setProcessVersion(Integer processVersion) {
		this.processVersion = processVersion;
	}

	public String getBoDefnId() {
		return boDefnId;
	}

	public void setBoDefnId(String boDefnId) {
		this.boDefnId = boDefnId;
	}

	public Integer getBoVersion() {
		return boVersion;
	}

	public void setBoVersion(Integer boVersion) {
		this.boVersion = boVersion;
	}

	public String getStateId() {
		return stateId;
	}

	public void setStateId(String stateId) {
		this.stateId = stateId;
	}

	public String getStateName() {
		return stateName;
	}

	public void setStateName(String stateName) {
		this.stateName = stateName;
	}

	public String getActivityStatus() {
		return activityStatus;
	}

	public void setActivityStatus(String activityStatus) {
		this.activityStatus = activityStatus;
	}

	public String getActivityId() {
		return activityId;
	}

	public void setActivityId(String activityId) {
		this.activityId = activityId;
	}

	public String getActivityName() {
		return activityName;
	}

	public void setActivityName(String activityName) {
		this.activityName = activityName;
	}

	public String getCreatedBy() {
		return createdBy;
	}

	public void setCreatedBy(String createdBy) {
		this.createdBy = createdBy;
	}

	public String getOwnerId() {
		return ownerId;
	}

	public void setOwnerId(String ownerId) {
		this.ownerId = ownerId;
	}

	public String getIsClosed() {
		return isClosed;
	}

	public void setIsClosed(String isClosed) {
		this.isClosed = isClosed;
	}

	public String getToBeRoutedTo() {
		return toBeRoutedTo;
	}

	public void setToBeRoutedTo(String toBeRoutedTo) {
		this.toBeRoutedTo = toBeRoutedTo;
	}

	public String getParentId() {
		return parentId;
	}

	public void setParentId(String parentId) {
		this.parentId = parentId;
	}

	public String getLastTouchedBy() {
		return lastTouchedBy;
	}

	public void setLastTouchedBy(String lastTouchedBy) {
		this.lastTouchedBy = lastTouchedBy;
	}

	public String getLastActivityPerformedBy() {
		return lastActivityPerformedBy;
	}

	public void setLastActivityPerformedBy(String lastActivityPerformedBy) {
		this.lastActivityPerformedBy = lastActivityPerformedBy;
	}

	public Integer getCurrentEscLevel() {
		return currentEscLevel;
	}

	public void setCurrentEscLevel(Integer currentEscLevel) {
		this.currentEscLevel = currentEscLevel;
	}

	public Integer getActualEscLevel() {
		return actualEscLevel;
	}

	public void setActualEscLevel(Integer actualEscLevel) {
		this.actualEscLevel = actualEscLevel;
	}

	public String getDocLinkUrl() {
		return docLinkUrl;
	}

	public void setDocLinkUrl(String docLinkUrl) {
		this.docLinkUrl = docLinkUrl;
	}

	public Date getCreationTime() {
		return creationTime;
	}

	public void setCreationTime(Date creationTime) {
		this.creationTime = creationTime;
	}

	public Date getEndOfLifeTime() {
		return endOfLifeTime;
	}

	public void setEndOfLifeTime(Date endOfLifeTime) {
		this.endOfLifeTime = endOfLifeTime;
	}

	public Date getNextEscalationDate() {
		return nextEscalationDate;
	}

	public void setNextEscalationDate(Date nextEscalationDate) {
		this.nextEscalationDate = nextEscalationDate;
	}

	public Date getRouteDate() {
		return routeDate;
	}

	public void setRouteDate(Date routeDate) {
		this.routeDate = routeDate;
	}

	public Date getTatBurstTime() {
		return tatBurstTime;
	}

	public void setTatBurstTime(Date tatBurstTime) {
		this.tatBurstTime = tatBurstTime;
	}

	public Date getTatEndTime() {
		return tatEndTime;
	}

	public void setTatEndTime(Date tatEndTime) {
		this.tatEndTime = tatEndTime;
	}

	public Date getTatStartTime() {
		return tatStartTime;
	}

	public void setTatStartTime(Date tatStartTime) {
		this.tatStartTime = tatStartTime;
	}

	public Date getUpdateTime() {
		return updateTime;
	}

	public void setUpdateTime(Date updateTime) {
		this.updateTime = updateTime;
	}

	public Integer getPageFrom() {
		return pageFrom;
	}

	public void setPageFrom(Integer pageFrom) {
		this.pageFrom = pageFrom;
	}

	public Integer getPageTo() {
		return pageTo;
	}

	public void setPageTo(Integer pageTo) {
		this.pageTo = pageTo;
	}
    
    
}