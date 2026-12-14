package com.google.android.material.search;

/** SearchBar.java */
class SearchBar$SavedState$1 implements android.os.Parcelable.ClassLoaderCreator {
    public SearchBar$SavedState$1() {}

    public com.google.android.material.search.SearchBar$SavedState createFromParcelTyped(android.os.Parcel parcel) {
        return new com.google.android.material.search.SearchBar$SavedState(parcel);
    }

    public com.google.android.material.search.SearchBar$SavedState createFromParcelTyped(android.os.Parcel parcel, ClassLoader classLoader) {
        return new com.google.android.material.search.SearchBar$SavedState(parcel, classLoader);
    }

    public Object createFromParcel(android.os.Parcel parcel) {
        com.google.android.material.search.SearchBar$SavedState savedState = this.createFromParcelTyped(parcel);
        return savedState;
    }

    public Object createFromParcel(android.os.Parcel parcel, ClassLoader classLoader) {
        com.google.android.material.search.SearchBar$SavedState savedState = this.createFromParcelTyped(parcel, classLoader);
        return savedState;
    }

    public com.google.android.material.search.SearchBar$SavedState[] newArrayTyped(int value) {
        return new com.google.android.material.search.SearchBar$SavedState[value];
    }

    public Object[] newArray(int value) {
        com.google.android.material.search.SearchBar$SavedState[] array = this.newArrayTyped(value);
        return array;
    }
}
