package com.adguard.flm.support;


public final class FilterListManagerConstants {
    private final int customGroupId;
    private final int smallestFilterId;
    private final int specialGroupId;
    private final int userRulesId;

    public FilterListManagerConstants(int userRulesId, int customGroupId, int specialGroupId, int smallestFilterId) {
        this.userRulesId = userRulesId;
        this.customGroupId = customGroupId;
        this.specialGroupId = specialGroupId;
        this.smallestFilterId = smallestFilterId;
    }

    public static FilterListManagerConstants copy$default(FilterListManagerConstants source, int userRulesId, int customGroupId, int specialGroupId, int smallestFilterId, int mask, Object obj) {
        if ((mask & 1) != 0) {
            userRulesId = source.userRulesId;
        }
        if ((mask & 2) != 0) {
            customGroupId = source.customGroupId;
        }
        if ((mask & 4) != 0) {
            specialGroupId = source.specialGroupId;
        }
        if ((mask & 8) != 0) {
            smallestFilterId = source.smallestFilterId;
        }
        return source.copy(userRulesId, customGroupId, specialGroupId, smallestFilterId);
    }

    public final int component1() {
        return this.userRulesId;
    }

    public final int component2() {
        return this.customGroupId;
    }

    public final int component3() {
        return this.specialGroupId;
    }

    public final int component4() {
        return this.smallestFilterId;
    }

    public final FilterListManagerConstants copy(int userRulesId, int customGroupId, int specialGroupId, int smallestFilterId) {
        return new FilterListManagerConstants(userRulesId, customGroupId, specialGroupId, smallestFilterId);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FilterListManagerConstants)) {
            return false;
        }
        FilterListManagerConstants source = (FilterListManagerConstants) obj;
        return this.userRulesId == source.userRulesId && this.customGroupId == source.customGroupId && this.specialGroupId == source.specialGroupId && this.smallestFilterId == source.smallestFilterId;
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
