package com.google.android.material.navigation;

/** NavigationView.java */
class NavigationView$SavedState$1 implements android.os.Parcelable.ClassLoaderCreator {
    public NavigationView$SavedState$1() {}

    public com.google.android.material.navigation.NavigationView$SavedState createFromParcelTyped(android.os.Parcel parcel) {
        return new com.google.android.material.navigation.NavigationView$SavedState(parcel, (ClassLoader) null);
    }

    public com.google.android.material.navigation.NavigationView$SavedState createFromParcelTyped(android.os.Parcel parcel, ClassLoader classLoader) {
        return new com.google.android.material.navigation.NavigationView$SavedState(parcel, classLoader);
    }

    public Object createFromParcel(android.os.Parcel parcel) {
        com.google.android.material.navigation.NavigationView$SavedState savedState = this.createFromParcelTyped(parcel);
        return savedState;
    }

    public Object createFromParcel(android.os.Parcel parcel, ClassLoader classLoader) {
        com.google.android.material.navigation.NavigationView$SavedState savedState = this.createFromParcelTyped(parcel, classLoader);
        return savedState;
    }

    public com.google.android.material.navigation.NavigationView$SavedState[] newArrayTyped(int value) {
        return new com.google.android.material.navigation.NavigationView$SavedState[value];
    }

    public Object[] newArray(int value) {
        com.google.android.material.navigation.NavigationView$SavedState[] array = this.newArrayTyped(value);
        return array;
    }
}
