package androidx.fragment.app;

/** BackStackRecordState.java */
class BackStackRecordState$1 implements android.os.Parcelable.Creator {
    public BackStackRecordState$1() {}

    public androidx.fragment.app.BackStackRecordState createFromParcelTyped(android.os.Parcel parcel) {
        return new androidx.fragment.app.BackStackRecordState(parcel);
    }

    public Object createFromParcel(android.os.Parcel parcel) {
        androidx.fragment.app.BackStackRecordState backStackRecordState = this.createFromParcelTyped(parcel);
        return backStackRecordState;
    }

    public androidx.fragment.app.BackStackRecordState[] newArrayTyped(int value) {
        return new androidx.fragment.app.BackStackRecordState[value];
    }

    public Object[] newArray(int value) {
        androidx.fragment.app.BackStackRecordState[] array = this.newArrayTyped(value);
        return array;
    }
}
