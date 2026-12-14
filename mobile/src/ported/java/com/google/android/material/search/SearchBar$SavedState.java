package com.google.android.material.search;

/** SearchBar.java */
class SearchBar$SavedState extends androidx.customview.view.AbsSavedState {
    public static final android.os.Parcelable.Creator CREATOR;
    String text;

    static {
        com.google.android.material.search.SearchBar$SavedState$1 item = new com.google.android.material.search.SearchBar$SavedState$1();
        CREATOR = item;
    }

    public SearchBar$SavedState(android.os.Parcel parcel) {
        this(parcel, (ClassLoader) null);
    }

    public SearchBar$SavedState(android.os.Parcel parcel, ClassLoader classLoader) {
        super(parcel, classLoader);
        String text = parcel.readString();
        this.text = text;
    }

    public SearchBar$SavedState(android.os.Parcelable parcelable) {
        super(parcelable);
    }

    public void writeToParcel(android.os.Parcel parcel, int value) {
        super.writeToParcel(parcel, value);
        String text2 = this.text;
        parcel.writeString(text2);
    }
}
