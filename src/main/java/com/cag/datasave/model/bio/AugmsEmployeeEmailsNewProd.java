package com.cag.datasave.model.bio;
import jakarta.persistence.*;

@Entity
@Table(name = "AUGMS_EMPLOYEE_EMAILS_NEW_PROD", schema = "AUGMENT_DATA")
public class AugmsEmployeeEmailsNewProd {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) // 🔹 use SEQUENCE if Oracle requires
    @Column(name = "ID")
    private Long id;

    @Column(name = "EMAIL_ID", length = 255, nullable = false)
    private String emailId;

    public AugmsEmployeeEmailsNewProd() {}


    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getEmailId() {
        return emailId;
    }

    public void setEmailId(String emailId) {
        this.emailId = emailId;
    }
}