package androidx.preference;

/** MultiSelectListPreference.java */
class MultiSelectListPreference$SavedState$1 implements android.os.Parcelable.Creator {
    public MultiSelectListPreference$SavedState$1() {}

    public androidx.preference.MultiSelectListPreference$SavedState createFromParcelTyped(android.os.Parcel parcel) {
        return new androidx.preference.MultiSelectListPreference$SavedState(parcel);
    }

    public Object createFromParcel(android.os.Parcel parcel) {
        androidx.preference.MultiSelectListPreference$SavedState savedState = this.createFromParcelTyped(parcel);
        return savedState;
    }

    public androidx.preference.MultiSelectListPreference$SavedState[] newArrayTyped(int value) {
        return new androidx.preference.MultiSelectListPreference$SavedState[value];
    }

    public Object[] newArray(int value) {
        androidx.preference.MultiSelectListPreference$SavedState[] array = this.newArrayTyped(value);
        return array;
    }
}
