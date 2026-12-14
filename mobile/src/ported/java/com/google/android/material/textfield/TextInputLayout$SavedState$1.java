package com.google.android.material.textfield;

/** TextInputLayout.java */
class TextInputLayout$SavedState$1 implements android.os.Parcelable.ClassLoaderCreator {
    public TextInputLayout$SavedState$1() {}

    public com.google.android.material.textfield.TextInputLayout$SavedState createFromParcelTyped(android.os.Parcel parcel) {
        return new com.google.android.material.textfield.TextInputLayout$SavedState(parcel, (ClassLoader) null);
    }

    public com.google.android.material.textfield.TextInputLayout$SavedState createFromParcelTyped(android.os.Parcel parcel, ClassLoader classLoader) {
        return new com.google.android.material.textfield.TextInputLayout$SavedState(parcel, classLoader);
    }

    public Object createFromParcel(android.os.Parcel parcel) {
        com.google.android.material.textfield.TextInputLayout$SavedState savedState = this.createFromParcelTyped(parcel);
        return savedState;
    }

    public Object createFromParcel(android.os.Parcel parcel, ClassLoader classLoader) {
        com.google.android.material.textfield.TextInputLayout$SavedState savedState = this.createFromParcelTyped(parcel, classLoader);
        return savedState;
    }

    public com.google.android.material.textfield.TextInputLayout$SavedState[] newArrayTyped(int value) {
        return new com.google.android.material.textfield.TextInputLayout$SavedState[value];
    }

    public Object[] newArray(int value) {
        com.google.android.material.textfield.TextInputLayout$SavedState[] array = this.newArrayTyped(value);
        return array;
    }
}
