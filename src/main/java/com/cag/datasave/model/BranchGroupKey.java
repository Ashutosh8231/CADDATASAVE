package com.cag.datasave.model;

import java.util.Objects;

public class BranchGroupKey {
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
    private final String parentDdoCode;

    public BranchGroupKey(String grantNo, String majorhdCode, String submajorhdCode,
                           String minorhdCode, String subhdCode, String ddoCode,
                           String detailhdCode, String finyear, String groupId,
                           String budgetCat, String parentDdoCode) {
        this.grantNo = grantNo;
        this.majorhdCode = majorhdCode;
        this.submajorhdCode = submajorhdCode;
        this.minorhdCode = minorhdCode;
        this.subhdCode = subhdCode;
        this.ddoCode = ddoCode;
        this.detailhdCode = detailhdCode;
        this.finyear = finyear;
        this.groupId = groupId;
        this.budgetCat = budgetCat;
        this.parentDdoCode = parentDdoCode;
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
    public String getParentDdoCode() { return parentDdoCode; }

    /**
     * Builds the key that matches the PARENT ddoCode instead of this branch's own ddoCode.
     * Used to look up the corresponding "field-with-branch" AFR row inserted during the Beams migration step.
     */
    public BudgetGroupKey toParentBudgetGroupKey() {
        return new BudgetGroupKey(
                grantNo, majorhdCode, submajorhdCode, minorhdCode,
                subhdCode, parentDdoCode, detailhdCode, finyear, groupId, budgetCat
        );
    }

    /** Equality intentionally EXCLUDES parentDdoCode — grouping is still by the standard 10 columns. */
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof BranchGroupKey)) return false;
        BranchGroupKey that = (BranchGroupKey) o;
        return Objects.equals(grantNo, that.grantNo)
            && Objects.equals(majorhdCode, that.majorhdCode)
            && Objects.equals(submajorhdCode, that.submajorhdCode)
            && Objects.equals(minorhdCode, that.minorhdCode)
            && Objects.equals(subhdCode, that.subhdCode)
            && Objects.equals(ddoCode, that.ddoCode)
            && Objects.equals(detailhdCode, that.detailhdCode)
            && Objects.equals(finyear, that.finyear)
            && Objects.equals(groupId, that.groupId)
            && Objects.equals(budgetCat, that.budgetCat);
    }

    @Override
    public int hashCode() {
        return Objects.hash(grantNo, majorhdCode, submajorhdCode, minorhdCode,
                subhdCode, ddoCode, detailhdCode, finyear, groupId, budgetCat);
    }
    
    @Override
    public String toString() {
        return "BranchGroupKey{grantNo=" + grantNo +
                ", majorhd=" + majorhdCode +
                ", submajorhd=" + submajorhdCode +
                ", minorhd=" + minorhdCode +
                ", subhd=" + subhdCode +
                ", ddoCode=" + ddoCode +
                ", detailhd=" + detailhdCode +
                ", finyear=" + finyear +
                ", groupId=" + groupId +
                ", budgetCat=" + budgetCat +
                ", parentDdoCode=" + parentDdoCode +
                '}';
    }
}