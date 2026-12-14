package com.google.android.material.search;

/** SearchView.java */
class SearchView$SavedState$1 implements android.os.Parcelable.ClassLoaderCreator {
    public SearchView$SavedState$1() {}

    public com.google.android.material.search.SearchView$SavedState createFromParcelTyped(android.os.Parcel parcel) {
        return new com.google.android.material.search.SearchView$SavedState(parcel);
    }

    public com.google.android.material.search.SearchView$SavedState createFromParcelTyped(android.os.Parcel parcel, ClassLoader classLoader) {
        return new com.google.android.material.search.SearchView$SavedState(parcel, classLoader);
    }

    public Object createFromParcel(android.os.Parcel parcel) {
        com.google.android.material.search.SearchView$SavedState savedState = this.createFromParcelTyped(parcel);
        return savedState;
    }

    public Object createFromParcel(android.os.Parcel parcel, ClassLoader classLoader) {
        com.google.android.material.search.SearchView$SavedState savedState = this.createFromParcelTyped(parcel, classLoader);
        return savedState;
    }

    public com.google.android.material.search.SearchView$SavedState[] newArrayTyped(int value) {
        return new com.google.android.material.search.SearchView$SavedState[value];
    }

    public Object[] newArray(int value) {
        com.google.android.material.search.SearchView$SavedState[] array = this.newArrayTyped(value);
        return array;
    }
}
