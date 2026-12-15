package com.google.android.material.internal;

import android.os.Parcel;
import android.os.Parcelable.Creator;

/** ParcelableSparseBooleanArray.java */
class ParcelableSparseBooleanArray$1 implements Creator {
    public ParcelableSparseBooleanArray$1() {
    }

    public ParcelableSparseBooleanArray createFromParcel(Parcel parcel) {
        int number = parcel.readInt();
        ParcelableSparseBooleanArray parcelableSparseBooleanArray = new ParcelableSparseBooleanArray(number);
        int[] indices = new int[number];
        boolean[] values = new boolean[number];
        parcel.readIntArray(indices);
        parcel.readBooleanArray(values);

        for (int index = 0; index < number; index++) {
            parcelableSparseBooleanArray.put(indices[index], values[index]);
        }

        return parcelableSparseBooleanArray;
    }

    public ParcelableSparseBooleanArray[] newArray(int number) {
        return new ParcelableSparseBooleanArray[number];
    }

}
