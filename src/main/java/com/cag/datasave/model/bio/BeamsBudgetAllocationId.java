package com.cag.datasave.model.bio;

import java.io.Serializable;
import java.util.Objects;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;

@Embeddable
public class BeamsBudgetAllocationId implements Serializable {

    @Column(name = "finyear")
    private String finyear;

    @Column(name = "section_code")
    private String sectionCode;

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

    @Column(name = "budget_cat")
    private String budgetCat;

    @Column(name = "ddo_code")
    private String ddoCode;

    @Column(name = "group_id")
    private String groupId;

    @Column(name = "budget_type")
    private String budgetType;

    @Column(name = "obj_code")
    private String objCode;

    @Column(name = "subobj_code")
    private String subobjCode;

    @Column(name = "sub_subobj_code")
    private String subSubobjCode;

    @Column(name = "allotted_id")
    private String allottedId;

	public String getFinyear() {
		return finyear;
	}

	public void setFinyear(String finyear) {
		this.finyear = finyear;
	}

	public String getSectionCode() {
		return sectionCode;
	}

	public void setSectionCode(String sectionCode) {
		this.sectionCode = sectionCode;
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

	public String getBudgetCat() {
		return budgetCat;
	}

	public void setBudgetCat(String budgetCat) {
		this.budgetCat = budgetCat;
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

	public String getBudgetType() {
		return budgetType;
	}

	public void setBudgetType(String budgetType) {
		this.budgetType = budgetType;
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

	public String getAllottedId() {
		return allottedId;
	}

	public void setAllottedId(String allottedId) {
		this.allottedId = allottedId;
	}

	@Override
	public int hashCode() {
		return Objects.hash(allottedId, budgetCat, budgetType, ddoCode, detailhdCode, finyear, grantNo, groupId,
				majorhdCode, minorhdCode, objCode, sectionCode, subSubobjCode, subhdCode, submajorhdCode, subobjCode);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		BeamsBudgetAllocationId other = (BeamsBudgetAllocationId) obj;
		return Objects.equals(allottedId, other.allottedId) && Objects.equals(budgetCat, other.budgetCat)
				&& Objects.equals(budgetType, other.budgetType) && Objects.equals(ddoCode, other.ddoCode)
				&& Objects.equals(detailhdCode, other.detailhdCode) && Objects.equals(finyear, other.finyear)
				&& Objects.equals(grantNo, other.grantNo) && Objects.equals(groupId, other.groupId)
				&& Objects.equals(majorhdCode, other.majorhdCode) && Objects.equals(minorhdCode, other.minorhdCode)
				&& Objects.equals(objCode, other.objCode) && Objects.equals(sectionCode, other.sectionCode)
				&& Objects.equals(subSubobjCode, other.subSubobjCode) && Objects.equals(subhdCode, other.subhdCode)
				&& Objects.equals(submajorhdCode, other.submajorhdCode) && Objects.equals(subobjCode, other.subobjCode);
	}

    // equals() and hashCode()
    
}