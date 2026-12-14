package androidx.preference;

/** EditTextPreference.java */
class EditTextPreference$SavedState$1 implements android.os.Parcelable.Creator {
    public EditTextPreference$SavedState$1() {}

    public androidx.preference.EditTextPreference$SavedState createFromParcelTyped(android.os.Parcel parcel) {
        return new androidx.preference.EditTextPreference$SavedState(parcel);
    }

    public Object createFromParcel(android.os.Parcel parcel) {
        androidx.preference.EditTextPreference$SavedState savedState = this.createFromParcelTyped(parcel);
        return savedState;
    }

    public androidx.preference.EditTextPreference$SavedState[] newArrayTyped(int value) {
        return new androidx.preference.EditTextPreference$SavedState[value];
    }

    public Object[] newArray(int value) {
        androidx.preference.EditTextPreference$SavedState[] array = this.newArrayTyped(value);
        return array;
    }
}
