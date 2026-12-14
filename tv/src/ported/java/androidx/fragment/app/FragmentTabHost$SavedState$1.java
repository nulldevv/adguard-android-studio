package androidx.fragment.app;

/** FragmentTabHost.java */
class FragmentTabHost$SavedState$1 implements android.os.Parcelable.Creator {
    public FragmentTabHost$SavedState$1() {}

    public androidx.fragment.app.FragmentTabHost$SavedState createFromParcelTyped(android.os.Parcel parcel) {
        return new androidx.fragment.app.FragmentTabHost$SavedState(parcel);
    }

    public Object createFromParcel(android.os.Parcel parcel) {
        androidx.fragment.app.FragmentTabHost$SavedState savedState = this.createFromParcelTyped(parcel);
        return savedState;
    }

    public androidx.fragment.app.FragmentTabHost$SavedState[] newArrayTyped(int value) {
        return new androidx.fragment.app.FragmentTabHost$SavedState[value];
    }

    public Object[] newArray(int value) {
        androidx.fragment.app.FragmentTabHost$SavedState[] array = this.newArrayTyped(value);
        return array;
    }
}
