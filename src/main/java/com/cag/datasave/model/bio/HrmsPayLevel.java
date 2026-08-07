package com.cag.datasave.model.bio;


import jakarta.persistence.*;

@Entity
@Table(name = "TM_HRMS_PAY_LEVEL", schema = "DEV_EGOV_DATA")
public class HrmsPayLevel {

    @Id
    @Column(name = "PAYL_ID")
    private Long paylId;

    @Column(name = "PAYL_NAME", length = 50)
    private String paylName;

    public Long getPaylId() {
        return paylId;
    }

    public void setPaylId(Long paylId) {
        this.paylId = paylId;
    }

    public String getPaylName() {
        return paylName;
    }

    public void setPaylName(String paylName) {
        this.paylName = paylName;
    }

    @Override
    public String toString() {
        return "HrmsPayLevel{" +
                "paylId=" + paylId +
                ", paylName='" + paylName + '\'' +
                '}';
    }
}
