package androidx.preference;

/** PreferenceGroup.java */
class PreferenceGroup$SavedState$1 implements android.os.Parcelable.Creator {
    public PreferenceGroup$SavedState$1() {}

    public androidx.preference.PreferenceGroup$SavedState createFromParcelTyped(android.os.Parcel parcel) {
        return new androidx.preference.PreferenceGroup$SavedState(parcel);
    }

    public Object createFromParcel(android.os.Parcel parcel) {
        androidx.preference.PreferenceGroup$SavedState savedState = this.createFromParcelTyped(parcel);
        return savedState;
    }

    public androidx.preference.PreferenceGroup$SavedState[] newArrayTyped(int value) {
        return new androidx.preference.PreferenceGroup$SavedState[value];
    }

    public Object[] newArray(int value) {
        androidx.preference.PreferenceGroup$SavedState[] array = this.newArrayTyped(value);
        return array;
    }
}
