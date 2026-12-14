package androidx.customview.view;

/** AbsSavedState.java */
class AbsSavedState$2 implements android.os.Parcelable.ClassLoaderCreator {
    public AbsSavedState$2() {}

    public androidx.customview.view.AbsSavedState createFromParcelTyped(android.os.Parcel parcel) {
        return this.createFromParcelTyped(parcel, (ClassLoader) null);
    }

    public androidx.customview.view.AbsSavedState createFromParcelTyped(android.os.Parcel parcel, ClassLoader classLoader) {
        android.os.Parcelable parcelable = parcel.readParcelable(classLoader);
        if (parcelable != null) {
            IllegalStateException illegalStateException = new IllegalStateException("superState must be null");
            throw illegalStateException;
        }
        return androidx.customview.view.AbsSavedState.EMPTY_STATE;
    }

    public Object createFromParcel(android.os.Parcel parcel) {
        androidx.customview.view.AbsSavedState absSavedState = this.createFromParcelTyped(parcel);
        return absSavedState;
    }

    public Object createFromParcel(android.os.Parcel parcel, ClassLoader classLoader) {
        androidx.customview.view.AbsSavedState absSavedState = this.createFromParcelTyped(parcel, classLoader);
        return absSavedState;
    }

    public androidx.customview.view.AbsSavedState[] newArrayTyped(int value) {
        return new androidx.customview.view.AbsSavedState[value];
    }

    public Object[] newArray(int value) {
        androidx.customview.view.AbsSavedState[] array = this.newArrayTyped(value);
        return array;
    }
}
