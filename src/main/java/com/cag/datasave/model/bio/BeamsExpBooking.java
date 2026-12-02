package com.cag.datasave.model.bio;

import java.math.BigDecimal;
import java.util.Date;

import jakarta.persistence.*;

@Entity
@Table(name = "Beams_exp_booking_2627_PROD_CLONE", schema = "DEV_EGOV_DATA")
public class BeamsExpBooking {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID")
    private Long id;

    @Column(name = "finyear")
    private String finyear;

    @Column(name = "grant_no")
    private String grantNo;

    @Column(name = "majorhd_code")
    private String majorhdCode;

    @Column(name = "submajorhd_code")
    private String submajorhdCode;

    @Column(name = "minorhd_code")
    private String minorhdCode;

    @Column(name = "subhd_code")
    private String subhdCode;

    @Column(name = "detailhd_code")
    private String detailhdCode;

    @Column(name = "ddo_code")
    private String ddoCode;

    @Column(name = "group_id")
    private String groupId;

    @Column(name = "obj_code")
    private String objCode;

    @Column(name = "subobj_code")
    private String subobjCode;

    @Column(name = "sub_subobj_code")
    private String subSubobjCode;

    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "bill_date")
    private Date billDate;

    @Column(name = "bill_no")
    private String billNo;

    @Lob
    @Column(name = "bill_details")
    private String billDetails;

    @Column(name = "exp_I")
    private BigDecimal expI;

    @Column(name = "remark_I")
    private String remarkI;

    @Column(name = "exp_A")
    private BigDecimal expA;

    @Column(name = "remark_A")
    private String remarkA;

    @Column(name = "exp_F")
    private BigDecimal expF;

    @Column(name = "remark_F")
    private String remarkF;

    @Column(name = "flag_A")
    private Boolean flagA;

    @Column(name = "flag_F")
    private Boolean flagF;

    @Column(name = "exp_created_id")
    private Integer expCreatedId;

    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "final_date")
    private Date finalDate;

    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "update_date")
    private Date updateDate;

    @Column(name = "update_by")
    private String updateBy;

    @Column(name = "Ac_head")
    private String acHead;

    @Column(name = "budget_cat")
    private String budgetCat;

    @Column(name = "parent_ddo_code")
    private String parentDdoCode;

    @Column(name = "bookingtype")
    private String bookingtype;

    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "chk_date")
    private Date chkDate;

    @Column(name = "chk_number")
    private String chkNumber;

    @Column(name = "beneficial")
    private String beneficial;

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getFinyear() {
		return finyear;
	}

	public void setFinyear(String finyear) {
		this.finyear = finyear;
	}

	public String getGrantNo() {
		return grantNo;
	}

	public void setGrantNo(String grantNo) {
		this.grantNo = grantNo;
	}

	public String getMajorhdCode() {
		return majorhdCode;
	}

	public void setMajorhdCode(String majorhdCode) {
		this.majorhdCode = majorhdCode;
	}

	public String getSubmajorhdCode() {
		return submajorhdCode;
	}

	public void setSubmajorhdCode(String submajorhdCode) {
		this.submajorhdCode = submajorhdCode;
	}

	public String getMinorhdCode() {
		return minorhdCode;
	}

	public void setMinorhdCode(String minorhdCode) {
		this.minorhdCode = minorhdCode;
	}

	public String getSubhdCode() {
		return subhdCode;
	}

	public void setSubhdCode(String subhdCode) {
		this.subhdCode = subhdCode;
	}

	public String getDetailhdCode() {
		return detailhdCode;
	}

	public void setDetailhdCode(String detailhdCode) {
		this.detailhdCode = detailhdCode;
	}

	public String getDdoCode() {
		return ddoCode;
	}

	public void setDdoCode(String ddoCode) {
		this.ddoCode = ddoCode;
	}

	public String getGroupId() {
		return groupId;
	}

	public void setGroupId(String groupId) {
		this.groupId = groupId;
	}

	public String getObjCode() {
		return objCode;
	}

	public void setObjCode(String objCode) {
		this.objCode = objCode;
	}

	public String getSubobjCode() {
		return subobjCode;
	}

	public void setSubobjCode(String subobjCode) {
		this.subobjCode = subobjCode;
	}

	public String getSubSubobjCode() {
		return subSubobjCode;
	}

	public void setSubSubobjCode(String subSubobjCode) {
		this.subSubobjCode = subSubobjCode;
	}

	public Date getBillDate() {
		return billDate;
	}

	public void setBillDate(Date billDate) {
		this.billDate = billDate;
	}

	public String getBillNo() {
		return billNo;
	}

	public void setBillNo(String billNo) {
		this.billNo = billNo;
	}

	public String getBillDetails() {
		return billDetails;
	}

	public void setBillDetails(String billDetails) {
		this.billDetails = billDetails;
	}

	public BigDecimal getExpI() {
		return expI;
	}

	public void setExpI(BigDecimal expI) {
		this.expI = expI;
	}

	public String getRemarkI() {
		return remarkI;
	}

	public void setRemarkI(String remarkI) {
		this.remarkI = remarkI;
	}

	public BigDecimal getExpA() {
		return expA;
	}

	public void setExpA(BigDecimal expA) {
		this.expA = expA;
	}

	public String getRemarkA() {
		return remarkA;
	}

	public void setRemarkA(String remarkA) {
		this.remarkA = remarkA;
	}

	public BigDecimal getExpF() {
		return expF;
	}

	public void setExpF(BigDecimal expF) {
		this.expF = expF;
	}

	public String getRemarkF() {
		return remarkF;
	}

	public void setRemarkF(String remarkF) {
		this.remarkF = remarkF;
	}

	public Boolean getFlagA() {
		return flagA;
	}

	public void setFlagA(Boolean flagA) {
		this.flagA = flagA;
	}

	public Boolean getFlagF() {
		return flagF;
	}

	public void setFlagF(Boolean flagF) {
		this.flagF = flagF;
	}

	public Integer getExpCreatedId() {
		return expCreatedId;
	}

	public void setExpCreatedId(Integer expCreatedId) {
		this.expCreatedId = expCreatedId;
	}

	public Date getFinalDate() {
		return finalDate;
	}

	public void setFinalDate(Date finalDate) {
		this.finalDate = finalDate;
	}

	public Date getUpdateDate() {
		return updateDate;
	}

	public void setUpdateDate(Date updateDate) {
		this.updateDate = updateDate;
	}

	public String getUpdateBy() {
		return updateBy;
	}

	public void setUpdateBy(String updateBy) {
		this.updateBy = updateBy;
	}

	public String getAcHead() {
		return acHead;
	}

	public void setAcHead(String acHead) {
		this.acHead = acHead;
	}

	public String getBudgetCat() {
		return budgetCat;
	}

	public void setBudgetCat(String budgetCat) {
		this.budgetCat = budgetCat;
	}

	public String getParentDdoCode() {
		return parentDdoCode;
	}

	public void setParentDdoCode(String parentDdoCode) {
		this.parentDdoCode = parentDdoCode;
	}

	public String getBookingtype() {
		return bookingtype;
	}

	public void setBookingtype(String bookingtype) {
		this.bookingtype = bookingtype;
	}

	public Date getChkDate() {
		return chkDate;
	}

	public void setChkDate(Date chkDate) {
		this.chkDate = chkDate;
	}

	public String getChkNumber() {
		return chkNumber;
	}

	public void setChkNumber(String chkNumber) {
		this.chkNumber = chkNumber;
	}

	public String getBeneficial() {
		return beneficial;
	}

	public void setBeneficial(String beneficial) {
		this.beneficial = beneficial;
	}
    
    
}