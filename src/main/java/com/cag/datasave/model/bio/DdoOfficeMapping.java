package com.cag.datasave.model.bio;

import jakarta.persistence.*;

@Entity
@Table(name = "tl_ddo_office_mapping",schema = "AUGMENT_DATA")
public class DdoOfficeMapping {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "ddo_cd")
    private String ddoCode;

    @Column(name = "ibems_office_name")
    private String ibemsOfficeName;

    @Column(name = "oios_office_name")
    private String oiosOfficeName;

    @Column(name = "dopt_office_name")
    private String doptOfficeName;

    @Column(name = "dopt_office_name_id")
    private String doptOfficeNameId;

    @Column(name = "verify")
    private String verify;

    @Column(name = "active")
    private Boolean active;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getDdoCode() {
        return ddoCode;
    }

    public void setDdoCode(String ddoCode) {
        this.ddoCode = ddoCode;
    }

    public String getIbemsOfficeName() {
        return ibemsOfficeName;
    }

    public void setIbemsOfficeName(String ibemsOfficeName) {
        this.ibemsOfficeName = ibemsOfficeName;
    }

    public String getOiosOfficeName() {
        return oiosOfficeName;
    }

    public void setOiosOfficeName(String oiosOfficeName) {
        this.oiosOfficeName = oiosOfficeName;
    }

    public String getDoptOfficeName() {
        return doptOfficeName;
    }

    public void setDoptOfficeName(String doptOfficeName) {
        this.doptOfficeName = doptOfficeName;
    }

    public String getDoptOfficeNameId() {
        return doptOfficeNameId;
    }

    public void setDoptOfficeNameId(String doptOfficeNameId) {
        this.doptOfficeNameId = doptOfficeNameId;
    }

    public String getVerify() {
        return verify;
    }

    public void setVerify(String verify) {
        this.verify = verify;
    }

    public Boolean getActive() {
        return active;
    }

    public void setActive(Boolean active) {
        this.active = active;
    }
}