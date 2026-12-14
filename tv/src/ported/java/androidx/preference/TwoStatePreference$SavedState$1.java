package androidx.preference;

/** TwoStatePreference.java */
class TwoStatePreference$SavedState$1 implements android.os.Parcelable.Creator {
    public TwoStatePreference$SavedState$1() {}

    public androidx.preference.TwoStatePreference$SavedState createFromParcelTyped(android.os.Parcel parcel) {
        return new androidx.preference.TwoStatePreference$SavedState(parcel);
    }

    public Object createFromParcel(android.os.Parcel parcel) {
        androidx.preference.TwoStatePreference$SavedState savedState = this.createFromParcelTyped(parcel);
        return savedState;
    }

    public androidx.preference.TwoStatePreference$SavedState[] newArrayTyped(int value) {
        return new androidx.preference.TwoStatePreference$SavedState[value];
    }

    public Object[] newArray(int value) {
        androidx.preference.TwoStatePreference$SavedState[] array = this.newArrayTyped(value);
        return array;
    }
}
