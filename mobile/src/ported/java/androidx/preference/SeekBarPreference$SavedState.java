package androidx.preference;

/** SeekBarPreference.java */
class SeekBarPreference$SavedState extends androidx.preference.Preference$BaseSavedState {
    public static final android.os.Parcelable.Creator CREATOR;
    int mMax;
    int mMin;
    int mSeekBarValue;

    static {
        androidx.preference.SeekBarPreference$SavedState$1 item = new androidx.preference.SeekBarPreference$SavedState$1();
        CREATOR = item;
    }

    public SeekBarPreference$SavedState(android.os.Parcel parcel) {
        super(parcel);
        int value = parcel.readInt();
        this.mSeekBarValue = value;
        int value2 = parcel.readInt();
        this.mMin = value2;
        int value3 = parcel.readInt();
        this.mMax = value3;
    }

    public SeekBarPreference$SavedState(android.os.Parcelable parcelable) {
        super(parcelable);
    }

    public void writeToParcel(android.os.Parcel parcel, int value) {
        super.writeToParcel(parcel, value);
        int value2 = this.mSeekBarValue;
        parcel.writeInt(value2);
        int value3 = this.mMin;
        parcel.writeInt(value3);
        int value4 = this.mMax;
        parcel.writeInt(value4);
    }
}
