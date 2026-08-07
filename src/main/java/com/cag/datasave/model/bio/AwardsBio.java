package com.cag.datasave.model.bio;

import jakarta.persistence.*;

@Entity
@Table(name = "TL_HRMS_SBOOK_EMP_AWARD_MISSING", schema = "DEV_EGOV_DATA")
public class AwardsBio {

    @Id
    @Column(name = "SBEA_ID")
    private Long id;

    @Column(name = "SBEA_EMPLOYEEID", length = 100)
    private String employeeId;

    @Column(name = "SBEA_NAME", length = 300)
    private String name;

    @Column(name = "SBEA_YEAR")
    private Integer year;

    @Column(name = "SBEA_DESCRIPTION", length = 1024)
    private String description;

    @Column(name = "SBEA_ATCH_URL", length = 200)
    private String attachmentUrl;

    @Column(name = "SBEA_TYPE", length = 300)
    private String type;

    @Column(name = "SBEA_ATCH_CAPTION", length = 200)
    private String attachmentCaption;

    @Column(name = "SBEA_AWARDEDBY", length = 300)
    private String awardedBy;

    // --- Getters & Setters ---
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getEmployeeId() {
        return employeeId;
    }

    public void setEmployeeId(String employeeId) {
        this.employeeId = employeeId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Integer getYear() {
        return year;
    }

    public void setYear(Integer year) {
        this.year = year;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getAttachmentUrl() {
        return attachmentUrl;
    }

    public void setAttachmentUrl(String attachmentUrl) {
        this.attachmentUrl = attachmentUrl;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getAttachmentCaption() {
        return attachmentCaption;
    }

    public void setAttachmentCaption(String attachmentCaption) {
        this.attachmentCaption = attachmentCaption;
    }

    public String getAwardedBy() {
        return awardedBy;
    }

    public void setAwardedBy(String awardedBy) {
        this.awardedBy = awardedBy;
    }
}

