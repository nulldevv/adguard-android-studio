package androidx.preference;

/** PreferenceGroup.java */
class PreferenceGroup$SavedState extends androidx.preference.Preference$BaseSavedState {
    public static final android.os.Parcelable.Creator CREATOR;
    int mInitialExpandedChildrenCount;

    static {
        androidx.preference.PreferenceGroup$SavedState$1 item = new androidx.preference.PreferenceGroup$SavedState$1();
        CREATOR = item;
    }

    public PreferenceGroup$SavedState(android.os.Parcel parcel) {
        super(parcel);
        int value = parcel.readInt();
        this.mInitialExpandedChildrenCount = value;
    }

    public PreferenceGroup$SavedState(android.os.Parcelable parcelable, int value) {
        super(parcelable);
        this.mInitialExpandedChildrenCount = value;
    }

    public void writeToParcel(android.os.Parcel parcel, int value) {
        super.writeToParcel(parcel, value);
        int value2 = this.mInitialExpandedChildrenCount;
        parcel.writeInt(value2);
    }
}
