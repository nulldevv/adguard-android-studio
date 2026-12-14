package com.google.android.material.badge;

/** BadgeState.java */
class BadgeState$State$1 implements android.os.Parcelable.Creator {
    public BadgeState$State$1() {}

    public com.google.android.material.badge.BadgeState$State createFromParcelTyped(android.os.Parcel parcel) {
        return new com.google.android.material.badge.BadgeState$State(parcel);
    }

    public Object createFromParcel(android.os.Parcel parcel) {
        com.google.android.material.badge.BadgeState$State state = this.createFromParcelTyped(parcel);
        return state;
    }

    public com.google.android.material.badge.BadgeState$State[] newArrayTyped(int value) {
        return new com.google.android.material.badge.BadgeState$State[value];
    }

    public Object[] newArray(int value) {
        com.google.android.material.badge.BadgeState$State[] array = this.newArrayTyped(value);
        return array;
    }
}
