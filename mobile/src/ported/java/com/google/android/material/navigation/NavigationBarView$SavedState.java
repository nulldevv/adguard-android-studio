package com.google.android.material.navigation;

/** NavigationBarView.java */
class NavigationBarView$SavedState extends androidx.customview.view.AbsSavedState {
    public static final android.os.Parcelable.Creator CREATOR;
    android.os.Bundle menuPresenterState;

    static {
        com.google.android.material.navigation.NavigationBarView$SavedState$1 item = new com.google.android.material.navigation.NavigationBarView$SavedState$1();
        CREATOR = item;
    }

    public NavigationBarView$SavedState(android.os.Parcel parcel, ClassLoader classLoader) {
        super(parcel, classLoader);
        if (classLoader != null) {
            this.readFromParcel(parcel, classLoader);
            return;
        }
        Class type = this.getClass();
        ClassLoader classLoader2 = type.getClassLoader();
        this.readFromParcel(parcel, classLoader2);
    }

    public NavigationBarView$SavedState(android.os.Parcelable parcelable) {
        super(parcelable);
    }

    private void readFromParcel(android.os.Parcel parcel, ClassLoader classLoader) {
        android.os.Bundle bundle = parcel.readBundle(classLoader);
        this.menuPresenterState = bundle;
    }

    public void writeToParcel(android.os.Parcel parcel, int value) {
        super.writeToParcel(parcel, value);
        android.os.Bundle bundle = this.menuPresenterState;
        parcel.writeBundle(bundle);
    }
}
