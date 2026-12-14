package com.google.android.material.navigation;

/** NavigationView.java */
public class NavigationView$SavedState extends androidx.customview.view.AbsSavedState {
    public static final android.os.Parcelable.Creator CREATOR;
    public android.os.Bundle menuState;

    static {
        com.google.android.material.navigation.NavigationView$SavedState$1 item = new com.google.android.material.navigation.NavigationView$SavedState$1();
        CREATOR = item;
    }

    public NavigationView$SavedState(android.os.Parcel parcel, ClassLoader classLoader) {
        super(parcel, classLoader);
        android.os.Bundle bundle = parcel.readBundle(classLoader);
        this.menuState = bundle;
    }

    public NavigationView$SavedState(android.os.Parcelable parcelable) {
        super(parcelable);
    }

    public void writeToParcel(android.os.Parcel parcel, int value) {
        super.writeToParcel(parcel, value);
        android.os.Bundle bundle = this.menuState;
        parcel.writeBundle(bundle);
    }
}
