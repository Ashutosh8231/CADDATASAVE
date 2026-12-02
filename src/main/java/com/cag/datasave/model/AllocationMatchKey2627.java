package com.cag.datasave.model;

import java.util.Objects;

public class AllocationMatchKey2627 {

    private final String ouIdParent;
    private final String detailHead;
    private final String grantNo;
    private final String majorHdCode;
    private final String minorHdCode;
    private final String subHdCode;
    private final String subMajorHdCode;
    private final String catCode;

    public AllocationMatchKey2627(String ouIdParent, String detailHead, String grantNo,
                                   String majorHdCode, String minorHdCode, String subHdCode,
                                   String subMajorHdCode, String catCode) {
        this.ouIdParent = ouIdParent;
        this.detailHead = detailHead;
        this.grantNo = grantNo;
        this.majorHdCode = majorHdCode;
        this.minorHdCode = minorHdCode;
        this.subHdCode = subHdCode;
        this.subMajorHdCode = subMajorHdCode;
        this.catCode = catCode;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof AllocationMatchKey2627)) return false;

        AllocationMatchKey2627 that = (AllocationMatchKey2627) o;

        return Objects.equals(ouIdParent, that.ouIdParent)
                && Objects.equals(detailHead, that.detailHead)
                && Objects.equals(grantNo, that.grantNo)
                && Objects.equals(majorHdCode, that.majorHdCode)
                && Objects.equals(minorHdCode, that.minorHdCode)
                && Objects.equals(subHdCode, that.subHdCode)
                && Objects.equals(subMajorHdCode, that.subMajorHdCode)
                && Objects.equals(catCode, that.catCode);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                ouIdParent,
                detailHead,
                grantNo,
                majorHdCode,
                minorHdCode,
                subHdCode,
                subMajorHdCode,
                catCode
        );
    }
}