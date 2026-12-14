package com.google.android.material.navigation;

/** NavigationBarPresenter.java */
class NavigationBarPresenter$SavedState$1 implements android.os.Parcelable.Creator {
    public NavigationBarPresenter$SavedState$1() {}

    public com.google.android.material.navigation.NavigationBarPresenter$SavedState createFromParcelTyped(android.os.Parcel parcel) {
        return new com.google.android.material.navigation.NavigationBarPresenter$SavedState(parcel);
    }

    public Object createFromParcel(android.os.Parcel parcel) {
        com.google.android.material.navigation.NavigationBarPresenter$SavedState savedState = this.createFromParcelTyped(parcel);
        return savedState;
    }

    public com.google.android.material.navigation.NavigationBarPresenter$SavedState[] newArrayTyped(int value) {
        return new com.google.android.material.navigation.NavigationBarPresenter$SavedState[value];
    }

    public Object[] newArray(int value) {
        com.google.android.material.navigation.NavigationBarPresenter$SavedState[] array = this.newArrayTyped(value);
        return array;
    }
}
