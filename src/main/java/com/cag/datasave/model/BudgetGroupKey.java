package com.cag.datasave.model;

import java.util.Objects;

public class BudgetGroupKey {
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
    

    public BudgetGroupKey(String grantNo, String majorhdCode, String submajorhdCode,
                           String minorhdCode, String subhdCode, String ddoCode,
                           String detailhdCode, String finyear, String groupId, String budgetCat) {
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
    }

    public String getDdoCode() { return ddoCode; }
    public String getFinyear() { return finyear; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof BudgetGroupKey)) return false;
        BudgetGroupKey that = (BudgetGroupKey) o;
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
    
    
    
    
    
    
    
}