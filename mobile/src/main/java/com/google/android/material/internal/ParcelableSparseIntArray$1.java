package com.google.android.material.internal;

import android.os.Parcel;
import android.os.Parcelable.Creator;

/** ParcelableSparseIntArray.java */
class ParcelableSparseIntArray$1 implements Creator {
    public ParcelableSparseIntArray$1() {
    }

    public ParcelableSparseIntArray createFromParcel(Parcel parcel) {
        int number = parcel.readInt();
        ParcelableSparseIntArray parcelableSparseIntArray = new ParcelableSparseIntArray(number);
        int[] indices = new int[number];
        int[] indices2 = new int[number];
        parcel.readIntArray(indices);
        parcel.readIntArray(indices2);

        for (int index = 0; index < number; index++) {
            parcelableSparseIntArray.put(indices[index], indices2[index]);
        }

        return parcelableSparseIntArray;
    }

    public ParcelableSparseIntArray[] newArray(int number) {
        return new ParcelableSparseIntArray[number];
    }

}
