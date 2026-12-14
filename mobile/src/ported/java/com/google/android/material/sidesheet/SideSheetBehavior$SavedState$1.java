package com.google.android.material.sidesheet;

/** SideSheetBehavior.java */
class SideSheetBehavior$SavedState$1 implements android.os.Parcelable.ClassLoaderCreator {
    public SideSheetBehavior$SavedState$1() {}

    public com.google.android.material.sidesheet.SideSheetBehavior$SavedState createFromParcelTyped(android.os.Parcel parcel) {
        return new com.google.android.material.sidesheet.SideSheetBehavior$SavedState(parcel, (ClassLoader) null);
    }

    public com.google.android.material.sidesheet.SideSheetBehavior$SavedState createFromParcelTyped(android.os.Parcel parcel, ClassLoader classLoader) {
        return new com.google.android.material.sidesheet.SideSheetBehavior$SavedState(parcel, classLoader);
    }

    public Object createFromParcel(android.os.Parcel parcel) {
        com.google.android.material.sidesheet.SideSheetBehavior$SavedState savedState = this.createFromParcelTyped(parcel);
        return savedState;
    }

    public Object createFromParcel(android.os.Parcel parcel, ClassLoader classLoader) {
        com.google.android.material.sidesheet.SideSheetBehavior$SavedState savedState = this.createFromParcelTyped(parcel, classLoader);
        return savedState;
    }

    public com.google.android.material.sidesheet.SideSheetBehavior$SavedState[] newArrayTyped(int value) {
        return new com.google.android.material.sidesheet.SideSheetBehavior$SavedState[value];
    }

    public Object[] newArray(int value) {
        com.google.android.material.sidesheet.SideSheetBehavior$SavedState[] array = this.newArrayTyped(value);
        return array;
    }
}
