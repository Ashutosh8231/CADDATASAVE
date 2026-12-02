package com.cag.datasave.model.bio;

import jakarta.persistence.*;

@Entity
@Table(
    name = "TL_IFMS_FUND_WITHDRAWAL_DTL_2627_PROD",
    schema = "DEV_EGOV_DATA"
)
public class TlIfmsFundWithdrawalDtl {

    @Id
    @Column(name = "FWDD_ID")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long fwddId;

    @Column(name = "WFOID", length = 100)
    private String wfoId;

    @Column(name = "FWDD_HEAD_ID")
    private Long fwddHeadId;

    @Column(name = "FWDD_PLAN")
    private Long fwddPlan;

    @Column(name = "FWDD_NONPLAN")
    private Long fwddNonPlan;

    @Column(name = "FWDD_REMARK", length = 200)
    private String fwddRemark;

    @Column(name = "FWDD_OBJECT", length = 100)
    private String fwddObject;

    @Column(name = "FWDD_SUB_OBJECT", length = 100)
    private String fwddSubObject;

    @Column(name = "FWDD_SUB_SUB_OBJECT", length = 100)
    private String fwddSubSubObject;

    @Column(name = "FWDD_AMOUNT", length = 100)
    private String fwddAmount;

    @Column(name = "FWDD_PROPOSED_AMOUNT", length = 100)
    private String fwddProposedAmount;

    @Column(name = "FWDD_ACN_AMT", length = 50)
    private String fwddAcnAmt;

	public Long getFwddId() {
		return fwddId;
	}

	public void setFwddId(Long fwddId) {
		this.fwddId = fwddId;
	}

	public String getWfoId() {
		return wfoId;
	}

	public void setWfoId(String wfoId) {
		this.wfoId = wfoId;
	}

	public Long getFwddHeadId() {
		return fwddHeadId;
	}

	public void setFwddHeadId(Long fwddHeadId) {
		this.fwddHeadId = fwddHeadId;
	}

	public Long getFwddPlan() {
		return fwddPlan;
	}

	public void setFwddPlan(Long fwddPlan) {
		this.fwddPlan = fwddPlan;
	}

	public Long getFwddNonPlan() {
		return fwddNonPlan;
	}

	public void setFwddNonPlan(Long fwddNonPlan) {
		this.fwddNonPlan = fwddNonPlan;
	}

	public String getFwddRemark() {
		return fwddRemark;
	}

	public void setFwddRemark(String fwddRemark) {
		this.fwddRemark = fwddRemark;
	}

	public String getFwddObject() {
		return fwddObject;
	}

	public void setFwddObject(String fwddObject) {
		this.fwddObject = fwddObject;
	}

	public String getFwddSubObject() {
		return fwddSubObject;
	}

	public void setFwddSubObject(String fwddSubObject) {
		this.fwddSubObject = fwddSubObject;
	}

	public String getFwddSubSubObject() {
		return fwddSubSubObject;
	}

	public void setFwddSubSubObject(String fwddSubSubObject) {
		this.fwddSubSubObject = fwddSubSubObject;
	}

	public String getFwddAmount() {
		return fwddAmount;
	}

	public void setFwddAmount(String fwddAmount) {
		this.fwddAmount = fwddAmount;
	}

	public String getFwddProposedAmount() {
		return fwddProposedAmount;
	}

	public void setFwddProposedAmount(String fwddProposedAmount) {
		this.fwddProposedAmount = fwddProposedAmount;
	}

	public String getFwddAcnAmt() {
		return fwddAcnAmt;
	}

	public void setFwddAcnAmt(String fwddAcnAmt) {
		this.fwddAcnAmt = fwddAcnAmt;
	}
    
    
}