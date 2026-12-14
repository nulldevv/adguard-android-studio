package com.google.android.material.bottomappbar;

/** BottomAppBar.java */
class BottomAppBar$SavedState extends androidx.customview.view.AbsSavedState {
    public static final android.os.Parcelable.Creator CREATOR;
    int fabAlignmentMode;
    boolean fabAttached;

    static {
        com.google.android.material.bottomappbar.BottomAppBar$SavedState$1 item = new com.google.android.material.bottomappbar.BottomAppBar$SavedState$1();
        CREATOR = item;
    }

    public BottomAppBar$SavedState(android.os.Parcel parcel, ClassLoader classLoader) {
        super(parcel, classLoader);
        int value = parcel.readInt();
        this.fabAlignmentMode = value;
        int value2 = parcel.readInt();
        if (value2 == 0) {
            this.fabAttached = false;
            return;
        }
        this.fabAttached = true;
    }

    public BottomAppBar$SavedState(android.os.Parcelable parcelable) {
        super(parcelable);
    }

    public void writeToParcel(android.os.Parcel parcel, int value) {
        super.writeToParcel(parcel, value);
        int value2 = this.fabAlignmentMode;
        parcel.writeInt(value2);
        boolean flag = this.fabAttached;
        parcel.writeInt((flag ? 1 : 0));
    }
}
