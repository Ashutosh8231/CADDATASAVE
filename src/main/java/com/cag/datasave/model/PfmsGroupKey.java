package com.cag.datasave.model;

public record PfmsGroupKey(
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

    public static PfmsGroupKey of(PfmsExpenditureProjection p) {

        return new PfmsGroupKey(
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
