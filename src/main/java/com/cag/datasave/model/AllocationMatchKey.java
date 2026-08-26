package com.cag.datasave.model;

import java.util.Objects;

public  class AllocationMatchKey {
    private final String ouIdParent;
    private final String detailHead;
    private final String grantNo;
    private final String majorHdCode;
    private final String minorHdCode;
    private final String subHdCode;
    private final String subMajorHdCode;
    private final String catCode;
    private final String groupCode;   // NEW

    public AllocationMatchKey(String ouIdParent, String detailHead, String grantNo,
                        String majorHdCode, String minorHdCode, String subHdCode,
                        String subMajorHdCode, String catCode, String groupCode) {
        this.ouIdParent = ouIdParent;
        this.detailHead = detailHead;
        this.grantNo = grantNo;
        this.majorHdCode = majorHdCode;
        this.minorHdCode = minorHdCode;
        this.subHdCode = subHdCode;
        this.subMajorHdCode = subMajorHdCode;
        this.catCode = catCode;
        this.groupCode = groupCode;   // NEW
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof AllocationMatchKey)) return false;
        AllocationMatchKey that = (AllocationMatchKey) o;
        return Objects.equals(ouIdParent, that.ouIdParent)
                && Objects.equals(detailHead, that.detailHead)
                && Objects.equals(grantNo, that.grantNo)
                && Objects.equals(majorHdCode, that.majorHdCode)
                && Objects.equals(minorHdCode, that.minorHdCode)
                && Objects.equals(subHdCode, that.subHdCode)
                && Objects.equals(subMajorHdCode, that.subMajorHdCode)
                && Objects.equals(catCode, that.catCode)
                && Objects.equals(groupCode, that.groupCode);   // NEW
    }

    @Override
    public int hashCode() {
        return Objects.hash(ouIdParent, detailHead, grantNo, majorHdCode,
                minorHdCode, subHdCode, subMajorHdCode, catCode, groupCode);   // NEW
    }
}