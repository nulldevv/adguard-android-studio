package androidx.fragment.app;

/** Fragment.java */
public class Fragment$SavedState implements android.os.Parcelable {
    public static final android.os.Parcelable.Creator CREATOR;
    final android.os.Bundle mState;

    static {
        androidx.fragment.app.Fragment$SavedState$1 item = new androidx.fragment.app.Fragment$SavedState$1();
        CREATOR = item;
    }

    public Fragment$SavedState(android.os.Bundle bundle) {
        this.mState = bundle;
    }

    public Fragment$SavedState(android.os.Parcel parcel, ClassLoader classLoader) {
        android.os.Bundle bundle = parcel.readBundle();
        this.mState = bundle;
        if (classLoader == null) {
            return;
        }
        if (bundle == null) {
            return;
        }
        bundle.setClassLoader(classLoader);
    }

    public int describeContents() {
        return 0;
    }

    public void writeToParcel(android.os.Parcel parcel, int value) {
        android.os.Bundle bundle = this.mState;
        parcel.writeBundle(bundle);
    }
}
