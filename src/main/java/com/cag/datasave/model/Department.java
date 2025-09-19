//package com.cag.datasave.model;
//
//
//import jakarta.persistence.*;
//
//@Entity
//@Table(name = "TM_HRMS_MINISTRY_DEPARTMENT", schema = "DEV_EGOV")
//public class Department {
//
//    @Id
//    @Column(name = "MINDEP_CODE", nullable = false)
//    private Long code;
//
//    @Column(name = "MINDEP_DESCP", length = 50)
//    private String description;
//
//    @Column(name = "ACTIVE")
//    private Integer active;   // assuming ACTIVE is 0/1
//
//    // --- Getters & Setters ---
//    public Long getCode() {
//        return code;
//    }
//
//    public void setCode(Long code) {
//        this.code = code;
//    }
//
//    public String getDescription() {
//        return description;
//    }
//
//    public void setDescription(String description) {
//        this.description = description;
//    }
//
//    public Integer getActive() {
//        return active;
//    }
//
//    public void setActive(Integer active) {
//        this.active = active;
//    }
//}
