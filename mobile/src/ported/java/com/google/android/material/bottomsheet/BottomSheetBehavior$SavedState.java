package com.google.android.material.bottomsheet;

/** BottomSheetBehavior.java */
public class BottomSheetBehavior$SavedState extends androidx.customview.view.AbsSavedState {
    public static final android.os.Parcelable.Creator CREATOR;
    boolean fitToContents;
    boolean hideable;
    int peekHeight;
    boolean skipCollapsed;
    final int state;

    static {
        com.google.android.material.bottomsheet.BottomSheetBehavior$SavedState$1 item = new com.google.android.material.bottomsheet.BottomSheetBehavior$SavedState$1();
        CREATOR = item;
    }

    public BottomSheetBehavior$SavedState(android.os.Parcel parcel) {
        this(parcel, (ClassLoader) null);
    }

    public BottomSheetBehavior$SavedState(android.os.Parcel parcel, ClassLoader classLoader) {
        super(parcel, classLoader);
        int value = parcel.readInt();
        this.state = value;
        int value2 = parcel.readInt();
        this.peekHeight = value2;
        int value3 = parcel.readInt();
        if (value3 != 1) {
            this.fitToContents = false;
            int value4 = parcel.readInt();
            if (value4 != 1) {
                this.hideable = false;
                int value5 = parcel.readInt();
                if (value5 != 1) {
                    this.skipCollapsed = false;
                    return;
                }
                this.skipCollapsed = true;
                return;
            }
            this.hideable = true;
            int value6 = parcel.readInt();
            if (value6 != 1) {
                this.skipCollapsed = false;
                return;
            }
            this.skipCollapsed = true;
            return;
        }
        this.fitToContents = true;
        int value7 = parcel.readInt();
        if (value7 != 1) {
            this.hideable = false;
            int value8 = parcel.readInt();
            if (value8 != 1) {
                this.skipCollapsed = false;
                return;
            }
            this.skipCollapsed = true;
            return;
        }
        this.hideable = true;
        int value9 = parcel.readInt();
        if (value9 != 1) {
            this.skipCollapsed = false;
            return;
        }
        this.skipCollapsed = true;
    }

    public BottomSheetBehavior$SavedState(android.os.Parcelable parcelable, int value) {
        super(parcelable);
        this.state = value;
    }

    public BottomSheetBehavior$SavedState(android.os.Parcelable parcelable, com.google.android.material.bottomsheet.BottomSheetBehavior bottomSheetBehavior) {
        super(parcelable);
        int value = bottomSheetBehavior.state;
        this.state = value;
        int value2 = com.google.android.material.bottomsheet.BottomSheetBehavior.access$1900(bottomSheetBehavior);
        this.peekHeight = value2;
        boolean flag = com.google.android.material.bottomsheet.BottomSheetBehavior.access$1400(bottomSheetBehavior);
        this.fitToContents = flag;
        boolean flag2 = bottomSheetBehavior.hideable;
        this.hideable = flag2;
        boolean flag3 = com.google.android.material.bottomsheet.BottomSheetBehavior.access$2000(bottomSheetBehavior);
        this.skipCollapsed = flag3;
    }

    public void writeToParcel(android.os.Parcel parcel, int value) {
        super.writeToParcel(parcel, value);
        int value2 = this.state;
        parcel.writeInt(value2);
        int value3 = this.peekHeight;
        parcel.writeInt(value3);
        boolean flag = this.fitToContents;
        parcel.writeInt((flag ? 1 : 0));
        boolean flag2 = this.hideable;
        parcel.writeInt((flag2 ? 1 : 0));
        boolean flag3 = this.skipCollapsed;
        parcel.writeInt((flag3 ? 1 : 0));
    }
}
