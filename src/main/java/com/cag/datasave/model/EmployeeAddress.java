//package com.cag.datasave.model;
//
//import jakarta.persistence.Column;
//import jakarta.persistence.Entity;
//import jakarta.persistence.GeneratedValue;
//import jakarta.persistence.GenerationType;
//import jakarta.persistence.Id;
//import jakarta.persistence.Table;
//
//
//@Entity
//@Table(name = "TL_HRMS_SBOOK_EMP_ADDRESS", schema = "DEV_EGOV")
//public class EmployeeAddress {
//
//    @Id
//    @GeneratedValue(strategy = GenerationType.IDENTITY)
//    @Column(name = "SEMA_ID")
//    private Long id;
//
//    @Column(name = "SEMA_EMPLOYEEID", length = 100, nullable = false)
//    private String employeeId;
//
//    @Column(name = "SEMA_ADDR_TYPE_ID")
//    private Integer addressTypeId;
//
//    @Column(name = "SEMA_ADDRESS", length = 500)
//    private String address;
//
//    @Column(name = "SEMA_SCJ_ID")
//    private Integer scjId;
//
//    public Long getId() {
//        return id;
//    }
//    public void setId(Long id) {
//        this.id = id;
//    }
//
//    public String getEmployeeId() {
//        return employeeId;
//    }
//    public void setEmployeeId(String employeeId) {
//        this.employeeId = employeeId;
//    }
//
//    public Integer getAddressTypeId() {
//        return addressTypeId;
//    }
//    public void setAddressTypeId(Integer addressTypeId) {
//        this.addressTypeId = addressTypeId;
//    }
//
//    public String getAddress() {
//        return address;
//    }
//    public void setAddress(String address) {
//        this.address = address;
//    }
//
//    public Integer getScjId() {
//        return scjId;
//    }
//    public void setScjId(Integer scjId) {
//        this.scjId = scjId;
//    }
//}