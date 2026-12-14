package com.google.android.material.stateful;

/** ExtendableSavedState.java */
class ExtendableSavedState$1 implements android.os.Parcelable.ClassLoaderCreator {
    public ExtendableSavedState$1() {}

    public com.google.android.material.stateful.ExtendableSavedState createFromParcelTyped(android.os.Parcel parcel) {
        return new com.google.android.material.stateful.ExtendableSavedState(parcel, (ClassLoader) null, (com.google.android.material.stateful.ExtendableSavedState$1) null);
    }

    public com.google.android.material.stateful.ExtendableSavedState createFromParcelTyped(android.os.Parcel parcel, ClassLoader classLoader) {
        return new com.google.android.material.stateful.ExtendableSavedState(parcel, classLoader, (com.google.android.material.stateful.ExtendableSavedState$1) null);
    }

    public Object createFromParcel(android.os.Parcel parcel) {
        com.google.android.material.stateful.ExtendableSavedState extendableSavedState = this.createFromParcelTyped(parcel);
        return extendableSavedState;
    }

    public Object createFromParcel(android.os.Parcel parcel, ClassLoader classLoader) {
        com.google.android.material.stateful.ExtendableSavedState extendableSavedState = this.createFromParcelTyped(parcel, classLoader);
        return extendableSavedState;
    }

    public com.google.android.material.stateful.ExtendableSavedState[] newArrayTyped(int value) {
        return new com.google.android.material.stateful.ExtendableSavedState[value];
    }

    public Object[] newArray(int value) {
        com.google.android.material.stateful.ExtendableSavedState[] array = this.newArrayTyped(value);
        return array;
    }
}
