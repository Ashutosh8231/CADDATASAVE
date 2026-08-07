package com.cag.datasave.model;

import com.cag.datasave.model.bio.BeamsExpBooking;

public record NonPfmsGroupKey(
        String finyear,
        String grantNo,
        String majorhdCode,
        String submajorhdCode,
        String minorhdCode,
        String subhdCode,
        String detailhdCode,
        String budgetCat,
        String ddoCode,
        String groupId) {

    public static NonPfmsGroupKey of(BeamsExpBooking b) {
        return new NonPfmsGroupKey(
                b.getFinyear(),
                b.getGrantNo(),
                b.getMajorhdCode(),
                b.getSubmajorhdCode(),
                b.getMinorhdCode(),
                b.getSubhdCode(),
                b.getDetailhdCode(),
                b.getBudgetCat(),
                b.getDdoCode(),
                b.getGroupId()
        );
    }
}