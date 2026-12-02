package com.cag.datasave.model.bio;

import java.math.BigDecimal;
import java.util.Date;

import jakarta.persistence.*;

@Entity
@Table(name = "AUGTX_WFOACTIVITYLOG_2627_PROD", schema = "AUGMENT_DATA")
public class AugtxWfoActivityLog {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(name = "WFOID")
    private String wfoId;

    @Column(name = "ACTIVITYSEQUENCE")
    private Integer activitySequence;

    @Column(name = "PROCESSID")
    private String processId;

    @Column(name = "PROCESSVERSION")
    private Integer processVersion;

    @Column(name = "STATEID")
    private String stateId;

    @Column(name = "STATENAME")
    private String stateName;

    @Column(name = "ACTIVITYID")
    private String activityId;

    @Column(name = "ACTIVITYNAME")
    private String activityName;

    @Column(name = "ACTIVITYDURATION")
    private BigDecimal activityDuration;

    @Column(name = "OUTCOMEID")
    private String outcomeId;

    @Column(name = "OUTCOMENAME")
    private String outcomeName;

    @Column(name = "ACTIVITYCLASS")
    private String activityClass;

    @Column(name = "ACTIVITYOWNER")
    private String activityOwner;

    @Column(name = "NEXTSTATEID")
    private String nextStateId;

    @Column(name = "WKFLMSG")
    private String wkflMsg;

    @Column(name = "SAMPLINGDONE")
    private String samplingDone;

    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "ACTIVITYENDTIME")
    private Date activityEndTime;

    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "ACTIVITYSTARTTIME")
    private Date activityStartTime;

	public String getWfoId() {
		return wfoId;
	}

	public void setWfoId(String wfoId) {
		this.wfoId = wfoId;
	}

	public Integer getActivitySequence() {
		return activitySequence;
	}

	public void setActivitySequence(Integer activitySequence) {
		this.activitySequence = activitySequence;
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

	public BigDecimal getActivityDuration() {
		return activityDuration;
	}

	public void setActivityDuration(BigDecimal activityDuration) {
		this.activityDuration = activityDuration;
	}

	public String getOutcomeId() {
		return outcomeId;
	}

	public void setOutcomeId(String outcomeId) {
		this.outcomeId = outcomeId;
	}

	public String getOutcomeName() {
		return outcomeName;
	}

	public void setOutcomeName(String outcomeName) {
		this.outcomeName = outcomeName;
	}

	public String getActivityClass() {
		return activityClass;
	}

	public void setActivityClass(String activityClass) {
		this.activityClass = activityClass;
	}

	public String getActivityOwner() {
		return activityOwner;
	}

	public void setActivityOwner(String activityOwner) {
		this.activityOwner = activityOwner;
	}

	public String getNextStateId() {
		return nextStateId;
	}

	public void setNextStateId(String nextStateId) {
		this.nextStateId = nextStateId;
	}

	public String getWkflMsg() {
		return wkflMsg;
	}

	public void setWkflMsg(String wkflMsg) {
		this.wkflMsg = wkflMsg;
	}

	public String getSamplingDone() {
		return samplingDone;
	}

	public void setSamplingDone(String samplingDone) {
		this.samplingDone = samplingDone;
	}

	public Date getActivityEndTime() {
		return activityEndTime;
	}

	public void setActivityEndTime(Date activityEndTime) {
		this.activityEndTime = activityEndTime;
	}

	public Date getActivityStartTime() {
		return activityStartTime;
	}

	public void setActivityStartTime(Date activityStartTime) {
		this.activityStartTime = activityStartTime;
	}
    
    
}
