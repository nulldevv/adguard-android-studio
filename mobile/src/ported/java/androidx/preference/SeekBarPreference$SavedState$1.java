package androidx.preference;

/** SeekBarPreference.java */
class SeekBarPreference$SavedState$1 implements android.os.Parcelable.Creator {
    public SeekBarPreference$SavedState$1() {}

    public androidx.preference.SeekBarPreference$SavedState createFromParcelTyped(android.os.Parcel parcel) {
        return new androidx.preference.SeekBarPreference$SavedState(parcel);
    }

    public Object createFromParcel(android.os.Parcel parcel) {
        androidx.preference.SeekBarPreference$SavedState savedState = this.createFromParcelTyped(parcel);
        return savedState;
    }

    public androidx.preference.SeekBarPreference$SavedState[] newArrayTyped(int value) {
        return new androidx.preference.SeekBarPreference$SavedState[value];
    }

    public Object[] newArray(int value) {
        androidx.preference.SeekBarPreference$SavedState[] array = this.newArrayTyped(value);
        return array;
    }
}
