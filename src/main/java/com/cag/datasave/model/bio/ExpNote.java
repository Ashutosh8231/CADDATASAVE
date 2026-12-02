package com.cag.datasave.model.bio;

import jakarta.persistence.*;


import java.time.LocalDateTime;

/** SQL Server table exp_note (one note / forward message on an expenditure booking). */
@Entity
@Table(name = "beams_exp_note_2526", schema = "dev_egov_data")

public class ExpNote {

    @Id
    @Column(name = "id", nullable = false)
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "exp_booked_id", nullable = false)
    private Integer expBookedId;

    @Column(name = "send_from_id", nullable = false, length = 50)
    private String sendFromId;

    @Column(name = "send_to_id", nullable = false, length = 50)
    private String sendToId;

    /** varchar(max) */
    @Column(name = "note")
    private String note;

    @Column(name = "notedate")
    private LocalDateTime noteDate;

    /** bit */
    @Column(name = "pending")
    private Boolean pending;

    /** column name is spelled "stauscode" in the table */
    @Column(name = "stauscode", length = 20)
    private String statusCode;

    @Column(name = "user_logedInIP", length = 50)
    private String userLoggedInIp;

    @Column(name = "finyear", nullable = false, length = 9)
    private String finYear;

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public Integer getExpBookedId() {
		return expBookedId;
	}

	public void setExpBookedId(Integer expBookedId) {
		this.expBookedId = expBookedId;
	}

	public String getSendFromId() {
		return sendFromId;
	}

	public void setSendFromId(String sendFromId) {
		this.sendFromId = sendFromId;
	}

	public String getSendToId() {
		return sendToId;
	}

	public void setSendToId(String sendToId) {
		this.sendToId = sendToId;
	}

	public String getNote() {
		return note;
	}

	public void setNote(String note) {
		this.note = note;
	}

	public LocalDateTime getNoteDate() {
		return noteDate;
	}

	public void setNoteDate(LocalDateTime noteDate) {
		this.noteDate = noteDate;
	}

	public Boolean getPending() {
		return pending;
	}

	public void setPending(Boolean pending) {
		this.pending = pending;
	}

	public String getStatusCode() {
		return statusCode;
	}

	public void setStatusCode(String statusCode) {
		this.statusCode = statusCode;
	}

	public String getUserLoggedInIp() {
		return userLoggedInIp;
	}

	public void setUserLoggedInIp(String userLoggedInIp) {
		this.userLoggedInIp = userLoggedInIp;
	}

	public String getFinYear() {
		return finYear;
	}

	public void setFinYear(String finYear) {
		this.finYear = finYear;
	}
    
    
}