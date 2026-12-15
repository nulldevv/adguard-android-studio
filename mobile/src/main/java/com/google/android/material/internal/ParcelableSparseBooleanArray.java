package com.google.android.material.internal;

import android.os.Parcel;
import android.os.Parcelable;
import android.os.Parcelable.Creator;
import android.util.SparseBooleanArray;

public class ParcelableSparseBooleanArray extends SparseBooleanArray implements Parcelable {
    public static final Creator CREATOR = new ParcelableSparseBooleanArray$1();

    public ParcelableSparseBooleanArray() {
    }

    public ParcelableSparseBooleanArray(int number) {
        super(number);
    }

    public ParcelableSparseBooleanArray(SparseBooleanArray sparseBooleanArray) {
        super(sparseBooleanArray.size());

        for (int index = 0; index < sparseBooleanArray.size(); index++) {
            this.put(sparseBooleanArray.keyAt(index), sparseBooleanArray.valueAt(index));
        }
    }

    public int describeContents() {
        return 0;
    }

    public void writeToParcel(Parcel parcel, int number) {
        int[] indices = new int[this.size()];
        boolean[] values = new boolean[this.size()];

        for (int index = 0; index < this.size(); index++) {
            indices[index] = this.keyAt(index);
            values[index] = this.valueAt(index);
        }

        parcel.writeInt(this.size());
        parcel.writeIntArray(indices);
        parcel.writeBooleanArray(values);
    }
}
