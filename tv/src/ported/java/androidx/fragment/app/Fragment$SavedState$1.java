package androidx.fragment.app;

/** Fragment.java */
class Fragment$SavedState$1 implements android.os.Parcelable.ClassLoaderCreator {
    public Fragment$SavedState$1() {}

    public androidx.fragment.app.Fragment$SavedState createFromParcelTyped(android.os.Parcel parcel) {
        return new androidx.fragment.app.Fragment$SavedState(parcel, (ClassLoader) null);
    }

    public androidx.fragment.app.Fragment$SavedState createFromParcelTyped(android.os.Parcel parcel, ClassLoader classLoader) {
        return new androidx.fragment.app.Fragment$SavedState(parcel, classLoader);
    }

    public Object createFromParcel(android.os.Parcel parcel) {
        androidx.fragment.app.Fragment$SavedState savedState = this.createFromParcelTyped(parcel);
        return savedState;
    }

    public Object createFromParcel(android.os.Parcel parcel, ClassLoader classLoader) {
        androidx.fragment.app.Fragment$SavedState savedState = this.createFromParcelTyped(parcel, classLoader);
        return savedState;
    }

    public androidx.fragment.app.Fragment$SavedState[] newArrayTyped(int value) {
        return new androidx.fragment.app.Fragment$SavedState[value];
    }

    public Object[] newArray(int value) {
        androidx.fragment.app.Fragment$SavedState[] array = this.newArrayTyped(value);
        return array;
    }
}
