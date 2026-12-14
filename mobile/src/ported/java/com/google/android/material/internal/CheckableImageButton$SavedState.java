package com.google.android.material.internal;

/** CheckableImageButton.java */
class CheckableImageButton$SavedState extends androidx.customview.view.AbsSavedState {
    public static final android.os.Parcelable.Creator CREATOR;
    boolean checked;

    static {
        com.google.android.material.internal.CheckableImageButton$SavedState$1 item = new com.google.android.material.internal.CheckableImageButton$SavedState$1();
        CREATOR = item;
    }

    public CheckableImageButton$SavedState(android.os.Parcel parcel, ClassLoader classLoader) {
        super(parcel, classLoader);
        this.readFromParcel(parcel);
    }

    public CheckableImageButton$SavedState(android.os.Parcelable parcelable) {
        super(parcelable);
    }

    private void readFromParcel(android.os.Parcel parcel) {
        int value = parcel.readInt();
        if (value != 1) {
            this.checked = false;
            return;
        }
        this.checked = true;
    }

    public void writeToParcel(android.os.Parcel parcel, int value) {
        super.writeToParcel(parcel, value);
        boolean flag = this.checked;
        parcel.writeInt((flag ? 1 : 0));
    }
}
