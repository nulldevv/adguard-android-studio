package com.google.android.material.internal;

/** CheckableImageButton.java */
class CheckableImageButton$SavedState$1 implements android.os.Parcelable.ClassLoaderCreator {
    public CheckableImageButton$SavedState$1() {}

    public com.google.android.material.internal.CheckableImageButton$SavedState createFromParcelTyped(android.os.Parcel parcel) {
        return new com.google.android.material.internal.CheckableImageButton$SavedState(parcel, (ClassLoader) null);
    }

    public com.google.android.material.internal.CheckableImageButton$SavedState createFromParcelTyped(android.os.Parcel parcel, ClassLoader classLoader) {
        return new com.google.android.material.internal.CheckableImageButton$SavedState(parcel, classLoader);
    }

    public Object createFromParcel(android.os.Parcel parcel) {
        com.google.android.material.internal.CheckableImageButton$SavedState savedState = this.createFromParcelTyped(parcel);
        return savedState;
    }

    public Object createFromParcel(android.os.Parcel parcel, ClassLoader classLoader) {
        com.google.android.material.internal.CheckableImageButton$SavedState savedState = this.createFromParcelTyped(parcel, classLoader);
        return savedState;
    }

    public com.google.android.material.internal.CheckableImageButton$SavedState[] newArrayTyped(int value) {
        return new com.google.android.material.internal.CheckableImageButton$SavedState[value];
    }

    public Object[] newArray(int value) {
        com.google.android.material.internal.CheckableImageButton$SavedState[] array = this.newArrayTyped(value);
        return array;
    }
}
