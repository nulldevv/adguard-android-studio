package com.adguard.flm.support;

import p522kotlin.Metadata;

/* JADX INFO: compiled from: FilterListManagerConstants.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0002\u0010\u0007J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J1\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\t¨\u0006\u0018"}, m19802d2 = {"Lcom/adguard/flm/support/FilterListManagerConstants;", "", "userRulesId", "", "customGroupId", "specialGroupId", "smallestFilterId", "(IIII)V", "getCustomGroupId", "()I", "getSmallestFilterId", "getSpecialGroupId", "getUserRulesId", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "toString", "", "flm_release"}, m19803k = 1, m19804mv = {1, 9, 0}, m19806xi = 48)
public final /* data */ class FilterListManagerConstants {
    private final int customGroupId;
    private final int smallestFilterId;
    private final int specialGroupId;
    private final int userRulesId;

    public FilterListManagerConstants(int i9, int i10, int i11, int i12) {
        this.userRulesId = i9;
        this.customGroupId = i10;
        this.specialGroupId = i11;
        this.smallestFilterId = i12;
    }

    public static /* synthetic */ FilterListManagerConstants copy$default(FilterListManagerConstants filterListManagerConstants, int i9, int i10, int i11, int i12, int i13, Object obj) {
        if ((i13 & 1) != 0) {
            i9 = filterListManagerConstants.userRulesId;
        }
        if ((i13 & 2) != 0) {
            i10 = filterListManagerConstants.customGroupId;
        }
        if ((i13 & 4) != 0) {
            i11 = filterListManagerConstants.specialGroupId;
        }
        if ((i13 & 8) != 0) {
            i12 = filterListManagerConstants.smallestFilterId;
        }
        return filterListManagerConstants.copy(i9, i10, i11, i12);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getUserRulesId() {
        return this.userRulesId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getCustomGroupId() {
        return this.customGroupId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getSpecialGroupId() {
        return this.specialGroupId;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getSmallestFilterId() {
        return this.smallestFilterId;
    }

    public final FilterListManagerConstants copy(int userRulesId, int customGroupId, int specialGroupId, int smallestFilterId) {
        return new FilterListManagerConstants(userRulesId, customGroupId, specialGroupId, smallestFilterId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FilterListManagerConstants)) {
            return false;
        }
        FilterListManagerConstants filterListManagerConstants = (FilterListManagerConstants) other;
        return this.userRulesId == filterListManagerConstants.userRulesId && this.customGroupId == filterListManagerConstants.customGroupId && this.specialGroupId == filterListManagerConstants.specialGroupId && this.smallestFilterId == filterListManagerConstants.smallestFilterId;
    }

    public final int getCustomGroupId() {
        return this.customGroupId;
    }

    public final int getSmallestFilterId() {
        return this.smallestFilterId;
    }

    public final int getSpecialGroupId() {
        return this.specialGroupId;
    }

    public final int getUserRulesId() {
        return this.userRulesId;
    }

    public int hashCode() {
        return (((((Integer.hashCode(this.userRulesId) * 31) + Integer.hashCode(this.customGroupId)) * 31) + Integer.hashCode(this.specialGroupId)) * 31) + Integer.hashCode(this.smallestFilterId);
    }

    public String toString() {
        return "FilterListManagerConstants(userRulesId=" + this.userRulesId + ", customGroupId=" + this.customGroupId + ", specialGroupId=" + this.specialGroupId + ", smallestFilterId=" + this.smallestFilterId + ")";
    }
}
