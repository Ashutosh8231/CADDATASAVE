package com.cag.datasave.model.bio;
import jakarta.persistence.*;
import java.util.Date;

@Entity
@Table(name = "TM_HRMS_CATEGORY", schema = "DEV_EGOV_DATA")
public class HrmsCategory {

    @Id
    @Column(name = "ID", length = 100, nullable = false)
    private String id;

    @Column(name = "CATEGORY_NAME", length = 100)
    private String categoryName;

    @Column(name = "STATUS", length = 100)
    private String status;

    @Column(name = "STATEID", length = 50)
    private String stateId; 

    @Column(name = "CREATEDBY", length = 50)
    private String createdBy;

    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "CREATEDON")
    private Date createdOn;

    @Column(name = "MODIFIEDBY", length = 50)
    private String modifiedBy;

    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "MODIFIEDON")
    private Date modifiedOn;

    public String getId() {
        return id;
    }
    public void setId(String id) {
        this.id = id;
    }

    public String getCategoryName() {
        return categoryName;
    }
    public void setCategoryName(String categoryName) {
        this.categoryName = categoryName;
    }

    public String getStatus() {
        return status;
    }
    public void setStatus(String status) {
        this.status = status;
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
}