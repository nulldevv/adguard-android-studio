package androidx.preference;

/** ListPreference.java */
class ListPreference$SavedState$1 implements android.os.Parcelable.Creator {
    public ListPreference$SavedState$1() {}

    public androidx.preference.ListPreference$SavedState createFromParcelTyped(android.os.Parcel parcel) {
        return new androidx.preference.ListPreference$SavedState(parcel);
    }

    public Object createFromParcel(android.os.Parcel parcel) {
        androidx.preference.ListPreference$SavedState savedState = this.createFromParcelTyped(parcel);
        return savedState;
    }

    public androidx.preference.ListPreference$SavedState[] newArrayTyped(int value) {
        return new androidx.preference.ListPreference$SavedState[value];
    }

    public Object[] newArray(int value) {
        androidx.preference.ListPreference$SavedState[] array = this.newArrayTyped(value);
        return array;
    }
}
