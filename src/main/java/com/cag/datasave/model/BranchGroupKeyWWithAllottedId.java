package com.cag.datasave.model;

import java.util.Objects;

import com.cag.datasave.model.bio.BudgetGroupKeyWithAllottedId;

public class BranchGroupKeyWWithAllottedId {
    private final String grantNo;
    private final String majorhdCode;
    private final String submajorhdCode;
    private final String minorhdCode;
    private final String subhdCode;
    private final String ddoCode;
    private final String detailhdCode;
    private final String finyear;
    private final String groupId;
    private final String budgetCat;
    private final String allottedId;

    public BranchGroupKeyWWithAllottedId(String grantNo, String majorhdCode, String submajorhdCode,
                                         String minorhdCode, String subhdCode, String ddoCode,
                                         String detailhdCode, String finyear, String groupId,
                                         String budgetCat, String allottedId) {
        this.grantNo = n(grantNo);
        this.majorhdCode = n(majorhdCode);
        this.submajorhdCode = n(submajorhdCode);
        this.minorhdCode = n(minorhdCode);
        this.subhdCode = n(subhdCode);
        this.ddoCode = n(ddoCode);
        this.detailhdCode = n(detailhdCode);
        this.finyear = n(finyear);
        this.groupId = n(groupId);
        this.budgetCat = n(budgetCat);
        this.allottedId = n(allottedId);
    }

    // trims so hidden spaces (CHAR padding) can't break matching
    private static String n(String s) {
        return s == null ? null : s.trim();
    }

    public String getGrantNo() { return grantNo; }
    public String getMajorhdCode() { return majorhdCode; }
    public String getSubmajorhdCode() { return submajorhdCode; }
    public String getMinorhdCode() { return minorhdCode; }
    public String getSubhdCode() { return subhdCode; }
    public String getDdoCode() { return ddoCode; }
    public String getDetailhdCode() { return detailhdCode; }
    public String getFinyear() { return finyear; }
    public String getGroupId() { return groupId; }
    public String getBudgetCat() { return budgetCat; }
    public String getAllottedId() { return allottedId; }

    /** Converts to the standard key used for the TT lookup (same fields, same order). */
    public BudgetGroupKeyWithAllottedId toBudgetGroupKeyWithAllottedId() {
        return new BudgetGroupKeyWithAllottedId(
                grantNo, majorhdCode, submajorhdCode, minorhdCode,
                subhdCode, ddoCode, detailhdCode, finyear, groupId, budgetCat, allottedId);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof BranchGroupKeyWWithAllottedId)) return false;
        BranchGroupKeyWWithAllottedId that = (BranchGroupKeyWWithAllottedId) o;
        return Objects.equals(grantNo, that.grantNo)
            && Objects.equals(majorhdCode, that.majorhdCode)
            && Objects.equals(submajorhdCode, that.submajorhdCode)
            && Objects.equals(minorhdCode, that.minorhdCode)
            && Objects.equals(subhdCode, that.subhdCode)
            && Objects.equals(ddoCode, that.ddoCode)
            && Objects.equals(detailhdCode, that.detailhdCode)
            && Objects.equals(finyear, that.finyear)
            && Objects.equals(groupId, that.groupId)
            && Objects.equals(budgetCat, that.budgetCat)
            && Objects.equals(allottedId, that.allottedId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(grantNo, majorhdCode, submajorhdCode, minorhdCode,
                subhdCode, ddoCode, detailhdCode, finyear, groupId, budgetCat, allottedId);
    }

    @Override
    public String toString() {
        return "BranchGroupKeyWWithAllottedId{grantNo=" + grantNo +
                ", majorhd=" + majorhdCode +
                ", submajorhd=" + submajorhdCode +
                ", minorhd=" + minorhdCode +
                ", subhd=" + subhdCode +
                ", ddoCode=" + ddoCode +
                ", detailhd=" + detailhdCode +
                ", finyear=" + finyear +
                ", groupId=" + groupId +
                ", budgetCat=" + budgetCat +
                ", allottedId=" + allottedId +
                '}';
    }
}