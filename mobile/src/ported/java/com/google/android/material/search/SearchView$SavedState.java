package com.google.android.material.search;

/** SearchView.java */
class SearchView$SavedState extends androidx.customview.view.AbsSavedState {
    public static final android.os.Parcelable.Creator CREATOR;
    String text;
    int visibility;

    static {
        com.google.android.material.search.SearchView$SavedState$1 item = new com.google.android.material.search.SearchView$SavedState$1();
        CREATOR = item;
    }

    public SearchView$SavedState(android.os.Parcel parcel) {
        this(parcel, (ClassLoader) null);
    }

    public SearchView$SavedState(android.os.Parcel parcel, ClassLoader classLoader) {
        super(parcel, classLoader);
        String text = parcel.readString();
        this.text = text;
        int value = parcel.readInt();
        this.visibility = value;
    }

    public SearchView$SavedState(android.os.Parcelable parcelable) {
        super(parcelable);
    }

    public void writeToParcel(android.os.Parcel parcel, int value) {
        super.writeToParcel(parcel, value);
        String text2 = this.text;
        parcel.writeString(text2);
        int value2 = this.visibility;
        parcel.writeInt(value2);
    }
}
