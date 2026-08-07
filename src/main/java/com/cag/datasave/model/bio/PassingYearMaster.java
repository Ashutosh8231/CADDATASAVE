package com.cag.datasave.model.bio;

import java.util.Date;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;

@Entity
@Table(name = "TM_HRMS_PASSING_YEAR", schema = "DEV_EGOV_DATA")
public class PassingYearMaster {
	    @Id
	    @Column(name = "PASSINGYEAR_ID")
	    private Long id;

	    @Column(name = "PASSING_YEAR", length = 50)
	    private String passingYear;

	    @Temporal(TemporalType.DATE)
	    @Column(name = "START_DATE")
	    private Date startDate;

	    @Temporal(TemporalType.DATE)
	    @Column(name = "END_DATE")
	    private Date endDate;

	    @Column(name = "STATEID", length = 50)
	    private String stateId;

	    @Column(name = "CREATEDBY", length = 100)
	    private String createdBy;

	    @Column(name = "MODIFIEDBY", length = 100)
	    private String modifiedBy;

	    @Temporal(TemporalType.TIMESTAMP)
	    @Column(name = "CREATEDON")
	    private Date createdOn;

	    @Temporal(TemporalType.TIMESTAMP)
	    @Column(name = "MODIFIEDON")
	    private Date modifiedOn;

		public Long getId() {
			return id;
		}

		public void setId(Long id) {
			this.id = id;
		}

		public String getPassingYear() {
			return passingYear;
		}

		public void setPassingYear(String passingYear) {
			this.passingYear = passingYear;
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
