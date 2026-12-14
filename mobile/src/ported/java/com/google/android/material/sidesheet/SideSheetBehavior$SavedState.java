package com.google.android.material.sidesheet;

/** SideSheetBehavior.java */
public class SideSheetBehavior$SavedState extends androidx.customview.view.AbsSavedState {
    public static final android.os.Parcelable.Creator CREATOR;
    final int state;

    static {
        com.google.android.material.sidesheet.SideSheetBehavior$SavedState$1 item = new com.google.android.material.sidesheet.SideSheetBehavior$SavedState$1();
        CREATOR = item;
    }

    public SideSheetBehavior$SavedState(android.os.Parcel parcel) {
        this(parcel, (ClassLoader) null);
    }

    public SideSheetBehavior$SavedState(android.os.Parcel parcel, ClassLoader classLoader) {
        super(parcel, classLoader);
        int value = parcel.readInt();
        this.state = value;
    }

    public SideSheetBehavior$SavedState(android.os.Parcelable parcelable, com.google.android.material.sidesheet.SideSheetBehavior sideSheetBehavior) {
        super(parcelable);
        int value = com.google.android.material.sidesheet.SideSheetBehavior.access$000(sideSheetBehavior);
        this.state = value;
    }

    public void writeToParcel(android.os.Parcel parcel, int value) {
        super.writeToParcel(parcel, value);
        int value2 = this.state;
        parcel.writeInt(value2);
    }
}
