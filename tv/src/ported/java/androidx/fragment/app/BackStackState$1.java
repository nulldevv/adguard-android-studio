package androidx.fragment.app;

/** BackStackState.java */
class BackStackState$1 implements android.os.Parcelable.Creator {
    public BackStackState$1() {}

    public androidx.fragment.app.BackStackState createFromParcelTyped(android.os.Parcel parcel) {
        return new androidx.fragment.app.BackStackState(parcel);
    }

    public Object createFromParcel(android.os.Parcel parcel) {
        androidx.fragment.app.BackStackState backStackState = this.createFromParcelTyped(parcel);
        return backStackState;
    }

    public androidx.fragment.app.BackStackState[] newArrayTyped(int value) {
        return new androidx.fragment.app.BackStackState[value];
    }

    public Object[] newArray(int value) {
        androidx.fragment.app.BackStackState[] array = this.newArrayTyped(value);
        return array;
    }
}
