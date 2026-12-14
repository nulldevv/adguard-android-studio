package com.google.android.material.appbar;

/** AppBarLayout.java */
public class AppBarLayout$BaseBehavior$SavedState extends androidx.customview.view.AbsSavedState {
    public static final android.os.Parcelable.Creator CREATOR;
    boolean firstVisibleChildAtMinimumHeight;
    int firstVisibleChildIndex;
    float firstVisibleChildPercentageShown;
    boolean fullyExpanded;
    boolean fullyScrolled;

    static {
        com.google.android.material.appbar.AppBarLayout$BaseBehavior$SavedState$1 item = new com.google.android.material.appbar.AppBarLayout$BaseBehavior$SavedState$1();
        CREATOR = item;
    }

    public AppBarLayout$BaseBehavior$SavedState(android.os.Parcel parcel, ClassLoader classLoader) {
        super(parcel, classLoader);
        byte value = parcel.readByte();
        if ((int) value == 0) {
            this.fullyScrolled = false;
            byte value2 = parcel.readByte();
            if ((int) value2 == 0) {
                this.fullyExpanded = false;
                int value3 = parcel.readInt();
                this.firstVisibleChildIndex = value3;
                float value4 = parcel.readFloat();
                this.firstVisibleChildPercentageShown = value4;
                byte value5 = parcel.readByte();
                if ((int) value5 == 0) {
                    this.firstVisibleChildAtMinimumHeight = false;
                    return;
                }
                this.firstVisibleChildAtMinimumHeight = true;
                return;
            }
            this.fullyExpanded = true;
            int value6 = parcel.readInt();
            this.firstVisibleChildIndex = value6;
            float value7 = parcel.readFloat();
            this.firstVisibleChildPercentageShown = value7;
            byte value8 = parcel.readByte();
            if ((int) value8 == 0) {
                this.firstVisibleChildAtMinimumHeight = false;
                return;
            }
            this.firstVisibleChildAtMinimumHeight = true;
            return;
        }
        this.fullyScrolled = true;
        byte value9 = parcel.readByte();
        if ((int) value9 == 0) {
            this.fullyExpanded = false;
            int value10 = parcel.readInt();
            this.firstVisibleChildIndex = value10;
            float value11 = parcel.readFloat();
            this.firstVisibleChildPercentageShown = value11;
            byte value12 = parcel.readByte();
            if ((int) value12 == 0) {
                this.firstVisibleChildAtMinimumHeight = false;
                return;
            }
            this.firstVisibleChildAtMinimumHeight = true;
            return;
        }
        this.fullyExpanded = true;
        int value13 = parcel.readInt();
        this.firstVisibleChildIndex = value13;
        float value14 = parcel.readFloat();
        this.firstVisibleChildPercentageShown = value14;
        byte value15 = parcel.readByte();
        if ((int) value15 == 0) {
            this.firstVisibleChildAtMinimumHeight = false;
            return;
        }
        this.firstVisibleChildAtMinimumHeight = true;
    }

    public AppBarLayout$BaseBehavior$SavedState(android.os.Parcelable parcelable) {
        super(parcelable);
    }

    public void writeToParcel(android.os.Parcel parcel, int value) {
        super.writeToParcel(parcel, value);
        boolean flag = this.fullyScrolled;
        byte value2 = (byte) (flag ? 1 : 0);
        parcel.writeByte(value2);
        boolean flag2 = this.fullyExpanded;
        byte value3 = (byte) (flag2 ? 1 : 0);
        parcel.writeByte(value3);
        int value4 = this.firstVisibleChildIndex;
        parcel.writeInt(value4);
        float value5 = this.firstVisibleChildPercentageShown;
        parcel.writeFloat(value5);
        boolean flag3 = this.firstVisibleChildAtMinimumHeight;
        byte value6 = (byte) (flag3 ? 1 : 0);
        parcel.writeByte(value6);
    }
}
