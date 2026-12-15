package com.google.android.material.internal;

import android.os.Parcel;
import android.os.Parcelable;
import android.os.Parcelable.Creator;
import android.util.SparseIntArray;

public class ParcelableSparseIntArray extends SparseIntArray implements Parcelable {
    public static final Creator CREATOR = new ParcelableSparseIntArray$1();

    public ParcelableSparseIntArray() {
    }

    public ParcelableSparseIntArray(int number) {
        super(number);
    }

    public ParcelableSparseIntArray(SparseIntArray sparseIntArray) {
        for (int index = 0; index < sparseIntArray.size(); index++) {
            this.put(sparseIntArray.keyAt(index), sparseIntArray.valueAt(index));
        }
    }

    public int describeContents() {
        return 0;
    }

    public void writeToParcel(Parcel parcel, int number) {
        int[] indices = new int[this.size()];
        int[] indices2 = new int[this.size()];

        for (int index = 0; index < this.size(); index++) {
            indices[index] = this.keyAt(index);
            indices2[index] = this.valueAt(index);
        }

        parcel.writeInt(this.size());
        parcel.writeIntArray(indices);
        parcel.writeIntArray(indices2);
    }
}
