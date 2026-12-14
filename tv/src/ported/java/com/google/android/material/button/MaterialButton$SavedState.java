package com.google.android.material.button;

/** MaterialButton.java */
class MaterialButton$SavedState extends androidx.customview.view.AbsSavedState {
    public static final android.os.Parcelable.Creator CREATOR;
    boolean checked;

    static {
        com.google.android.material.button.MaterialButton$SavedState$1 item = new com.google.android.material.button.MaterialButton$SavedState$1();
        CREATOR = item;
    }

    public MaterialButton$SavedState(android.os.Parcel parcel, ClassLoader classLoader) {
        super(parcel, classLoader);
        if (classLoader != null) {
            this.readFromParcel(parcel);
            return;
        }
        Class type = this.getClass();
        type.getClassLoader();
        this.readFromParcel(parcel);
    }

    public MaterialButton$SavedState(android.os.Parcelable parcelable) {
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
