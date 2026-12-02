package com.cag.datasave.model.bio;

import jakarta.persistence.*;

@Entity
@Table(name = "TOUR_TEMP_WORKFLOW_3", schema = "DEV_EGOV_DATA")
public class TourTempWorkflow {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    //@SequenceGenerator(name = "tour_seq", sequenceName = "TOUR_TEMP_WORKFLOW_SEQ", allocationSize = 1)
    private Long id;

    @Column(name = "EMPLOYEE_ID")
    private Long employeeId; // will keep null

    @Column(name = "OU_ID") 
    private Long ouId;

    @Column(name = "INIT_TRAVEL_REVIEWER_EMAIL")
    private String initTravelReviewerEmail;

    @Column(name = "INIT_TRAVEL_REVIEWER_ID")
    private Long initTravelReviewerId;

    @Column(name = "INTER_TRAVEL_APPROVER_EMAIL")
    private String interTravelApproverEmail;

    @Column(name = "INTER_TRAVEL_APPROVER_ID")
    private Long interTravelApproverId;

    @Column(name = "FINAL_SANCTION_AUTH_EMAIL")
    private String finalSanctionAuthEmail;

    @Column(name = "FINAL_SANCTION_AUTH_ID")
    private Long finalSanctionAuthId;

    @Column(name = "OFFICE_CODE")
    private String officeCode;

    @Column(name = "EMPLOYEE_EMAIL")
    private String employeeEmail;
    
	@Column(name="PROPOSAL_TYPE")
	private String proposalType;

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public Long getEmployeeId() {
		return employeeId;
	}

	public void setEmployeeId(Long employeeId) {
		this.employeeId = employeeId;
	}

	public Long getOuId() {
		return ouId;
	}

	public void setOuId(Long ouId) {
		this.ouId = ouId;
	}

	public String getInitTravelReviewerEmail() {
		return initTravelReviewerEmail;
	}

	public void setInitTravelReviewerEmail(String initTravelReviewerEmail) {
		this.initTravelReviewerEmail = initTravelReviewerEmail;
	}

	public Long getInitTravelReviewerId() {
		return initTravelReviewerId;
	}

	public void setInitTravelReviewerId(Long initTravelReviewerId) {
		this.initTravelReviewerId = initTravelReviewerId;
	}

	public String getInterTravelApproverEmail() {
		return interTravelApproverEmail;
	}

	public void setInterTravelApproverEmail(String interTravelApproverEmail) {
		this.interTravelApproverEmail = interTravelApproverEmail;
	}

	public Long getInterTravelApproverId() {
		return interTravelApproverId;
	}

	public void setInterTravelApproverId(Long interTravelApproverId) {
		this.interTravelApproverId = interTravelApproverId;
	}

	public String getFinalSanctionAuthEmail() {
		return finalSanctionAuthEmail;
	}

	public void setFinalSanctionAuthEmail(String finalSanctionAuthEmail) {
		this.finalSanctionAuthEmail = finalSanctionAuthEmail;
	}

	public Long getFinalSanctionAuthId() {
		return finalSanctionAuthId;
	}

	public void setFinalSanctionAuthId(Long finalSanctionAuthId) {
		this.finalSanctionAuthId = finalSanctionAuthId;
	}

	public String getOfficeCode() {
		return officeCode;
	}

	public void setOfficeCode(String officeCode) {
		this.officeCode = officeCode;
	}

	public String getEmployeeEmail() {
		return employeeEmail;
	}

	public void setEmployeeEmail(String employeeEmail) {
		this.employeeEmail = employeeEmail;
	}

	public String getProposalType() {
		return proposalType;
	}

	public void setProposalType(String proposalType) {
		this.proposalType = proposalType;
	}

	
    // getters setters
    
}