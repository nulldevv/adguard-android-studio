package androidx.fragment.app;

/** FragmentManagerState.java */
class FragmentManagerState$1 implements android.os.Parcelable.Creator {
    public FragmentManagerState$1() {}

    public androidx.fragment.app.FragmentManagerState createFromParcelTyped(android.os.Parcel parcel) {
        return new androidx.fragment.app.FragmentManagerState(parcel);
    }

    public Object createFromParcel(android.os.Parcel parcel) {
        androidx.fragment.app.FragmentManagerState fragmentManagerState = this.createFromParcelTyped(parcel);
        return fragmentManagerState;
    }

    public androidx.fragment.app.FragmentManagerState[] newArrayTyped(int value) {
        return new androidx.fragment.app.FragmentManagerState[value];
    }

    public Object[] newArray(int value) {
        androidx.fragment.app.FragmentManagerState[] array = this.newArrayTyped(value);
        return array;
    }
}
