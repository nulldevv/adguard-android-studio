package androidx.fragment.app;

/** FragmentState.java */
class FragmentState$1 implements android.os.Parcelable.Creator {
    public FragmentState$1() {}

    public androidx.fragment.app.FragmentState createFromParcelTyped(android.os.Parcel parcel) {
        return new androidx.fragment.app.FragmentState(parcel);
    }

    public Object createFromParcel(android.os.Parcel parcel) {
        androidx.fragment.app.FragmentState fragmentState = this.createFromParcelTyped(parcel);
        return fragmentState;
    }

    public androidx.fragment.app.FragmentState[] newArrayTyped(int value) {
        return new androidx.fragment.app.FragmentState[value];
    }

    public Object[] newArray(int value) {
        androidx.fragment.app.FragmentState[] array = this.newArrayTyped(value);
        return array;
    }
}
