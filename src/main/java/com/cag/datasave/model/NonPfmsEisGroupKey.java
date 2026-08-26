package com.cag.datasave.model;

public record NonPfmsEisGroupKey(
        String grantNo,
        String majorhdCode,
        String submajorhdCode,
        String minorhdCode,
        String subhdCode,
        String ddoCode,
        String detailhdCode,
        String finyear,
        String groupId,
        String budgetCat
) {

    public static NonPfmsEisGroupKey of(
            NonPfmsEisBillProjection p) {

        return new NonPfmsEisGroupKey(
                p.getGrantNo(),
                p.getMajorhdCode(),
                p.getSubmajorhdCode(),
                p.getMinorhdCode(),
                p.getSubhdCode(),
                p.getDdoCode(),
                p.getDetailhdCode(),
                p.getFinyear(),
                p.getGroupId(),
                p.getBudgetCat()
        );
    }
}