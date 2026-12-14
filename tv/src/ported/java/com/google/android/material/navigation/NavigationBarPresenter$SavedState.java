package com.google.android.material.navigation;

/** NavigationBarPresenter.java */
class NavigationBarPresenter$SavedState implements android.os.Parcelable {
    public static final android.os.Parcelable.Creator CREATOR;
    com.google.android.material.internal.ParcelableSparseArray badgeSavedStates;
    int selectedItemId;

    static {
        com.google.android.material.navigation.NavigationBarPresenter$SavedState$1 item = new com.google.android.material.navigation.NavigationBarPresenter$SavedState$1();
        CREATOR = item;
    }

    public NavigationBarPresenter$SavedState() {}

    public NavigationBarPresenter$SavedState(android.os.Parcel parcel) {
        int value = parcel.readInt();
        this.selectedItemId = value;
        Class type = this.getClass();
        ClassLoader classLoader = type.getClassLoader();
        android.os.Parcelable parcelable = parcel.readParcelable(classLoader);
        com.google.android.material.internal.ParcelableSparseArray parcelableSparseArray = (com.google.android.material.internal.ParcelableSparseArray) parcelable;
        this.badgeSavedStates = parcelableSparseArray;
    }

    public int describeContents() {
        return 0;
    }

    public void writeToParcel(android.os.Parcel parcel, int value) {
        int value2 = this.selectedItemId;
        parcel.writeInt(value2);
        com.google.android.material.internal.ParcelableSparseArray parcelableSparseArray = this.badgeSavedStates;
        parcel.writeParcelable((android.os.Parcelable) parcelableSparseArray, 0);
    }
}
