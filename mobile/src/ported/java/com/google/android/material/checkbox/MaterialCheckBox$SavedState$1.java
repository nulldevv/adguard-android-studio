package com.google.android.material.checkbox;

/** MaterialCheckBox.java */
class MaterialCheckBox$SavedState$1 implements android.os.Parcelable.Creator {
    public MaterialCheckBox$SavedState$1() {}

    public com.google.android.material.checkbox.MaterialCheckBox$SavedState createFromParcelTyped(android.os.Parcel parcel) {
        return new com.google.android.material.checkbox.MaterialCheckBox$SavedState(parcel, (com.google.android.material.checkbox.MaterialCheckBox$1) null);
    }

    public Object createFromParcel(android.os.Parcel parcel) {
        com.google.android.material.checkbox.MaterialCheckBox$SavedState savedState = this.createFromParcelTyped(parcel);
        return savedState;
    }

    public com.google.android.material.checkbox.MaterialCheckBox$SavedState[] newArrayTyped(int value) {
        return new com.google.android.material.checkbox.MaterialCheckBox$SavedState[value];
    }

    public Object[] newArray(int value) {
        com.google.android.material.checkbox.MaterialCheckBox$SavedState[] array = this.newArrayTyped(value);
        return array;
    }
}
