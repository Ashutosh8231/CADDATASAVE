package com.cag.datasave.model.bio;

import java.util.Date;
import jakarta.persistence.*;

@Entity
@Table(name = "TM_HRMS_SUBCADRE", schema = "DEV_EGOV_DATA")
public class SubCadreMaster {
    	@Id
	    @Column(name = "SUB_CADRE_ID")
	    private Long subCadreId;

	    @Column(name = "SUBCADRE_NAME", length = 200)
	    private String subCadreName;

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

		public Long getSubCadreId() {
			return subCadreId;
		}

		public void setSubCadreId(Long subCadreId) {
			this.subCadreId = subCadreId;
		}

		public String getSubCadreName() {
			return subCadreName;
		}

		public void setSubCadreName(String subCadreName) {
			this.subCadreName = subCadreName;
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
