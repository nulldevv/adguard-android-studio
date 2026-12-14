package com.google.android.material.appbar;

/** AppBarLayout.java */
class AppBarLayout$BaseBehavior$SavedState$1 implements android.os.Parcelable.ClassLoaderCreator {
    public AppBarLayout$BaseBehavior$SavedState$1() {}

    public com.google.android.material.appbar.AppBarLayout$BaseBehavior$SavedState createFromParcelTyped(android.os.Parcel parcel) {
        return new com.google.android.material.appbar.AppBarLayout$BaseBehavior$SavedState(parcel, (ClassLoader) null);
    }

    public com.google.android.material.appbar.AppBarLayout$BaseBehavior$SavedState createFromParcelTyped(android.os.Parcel parcel, ClassLoader classLoader) {
        return new com.google.android.material.appbar.AppBarLayout$BaseBehavior$SavedState(parcel, classLoader);
    }

    public Object createFromParcel(android.os.Parcel parcel) {
        com.google.android.material.appbar.AppBarLayout$BaseBehavior$SavedState savedState = this.createFromParcelTyped(parcel);
        return savedState;
    }

    public Object createFromParcel(android.os.Parcel parcel, ClassLoader classLoader) {
        com.google.android.material.appbar.AppBarLayout$BaseBehavior$SavedState savedState = this.createFromParcelTyped(parcel, classLoader);
        return savedState;
    }

    public com.google.android.material.appbar.AppBarLayout$BaseBehavior$SavedState[] newArrayTyped(int value) {
        return new com.google.android.material.appbar.AppBarLayout$BaseBehavior$SavedState[value];
    }

    public Object[] newArray(int value) {
        com.google.android.material.appbar.AppBarLayout$BaseBehavior$SavedState[] array = this.newArrayTyped(value);
        return array;
    }
}
