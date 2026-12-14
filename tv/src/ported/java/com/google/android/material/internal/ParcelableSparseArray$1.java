package com.google.android.material.internal;

/** ParcelableSparseArray.java */
class ParcelableSparseArray$1 implements android.os.Parcelable.ClassLoaderCreator {
    public ParcelableSparseArray$1() {}

    public com.google.android.material.internal.ParcelableSparseArray createFromParcelTyped(android.os.Parcel parcel) {
        return new com.google.android.material.internal.ParcelableSparseArray(parcel, (ClassLoader) null);
    }

    public com.google.android.material.internal.ParcelableSparseArray createFromParcelTyped(android.os.Parcel parcel, ClassLoader classLoader) {
        return new com.google.android.material.internal.ParcelableSparseArray(parcel, classLoader);
    }

    public Object createFromParcel(android.os.Parcel parcel) {
        com.google.android.material.internal.ParcelableSparseArray parcelableSparseArray = this.createFromParcelTyped(parcel);
        return parcelableSparseArray;
    }

    public Object createFromParcel(android.os.Parcel parcel, ClassLoader classLoader) {
        com.google.android.material.internal.ParcelableSparseArray parcelableSparseArray = this.createFromParcelTyped(parcel, classLoader);
        return parcelableSparseArray;
    }

    public com.google.android.material.internal.ParcelableSparseArray[] newArrayTyped(int value) {
        return new com.google.android.material.internal.ParcelableSparseArray[value];
    }

    public Object[] newArray(int value) {
        com.google.android.material.internal.ParcelableSparseArray[] array = this.newArrayTyped(value);
        return array;
    }
}
