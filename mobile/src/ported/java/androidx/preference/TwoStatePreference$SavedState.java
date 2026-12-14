package androidx.preference;

/** TwoStatePreference.java */
class TwoStatePreference$SavedState extends androidx.preference.Preference$BaseSavedState {
    public static final android.os.Parcelable.Creator CREATOR;
    boolean mChecked;

    static {
        androidx.preference.TwoStatePreference$SavedState$1 item = new androidx.preference.TwoStatePreference$SavedState$1();
        CREATOR = item;
    }

    public TwoStatePreference$SavedState(android.os.Parcel parcel) {
        super(parcel);
        int value = parcel.readInt();
        if (value != 1) {
            this.mChecked = false;
            return;
        }
        this.mChecked = true;
    }

    public TwoStatePreference$SavedState(android.os.Parcelable parcelable) {
        super(parcelable);
    }

    public void writeToParcel(android.os.Parcel parcel, int value) {
        super.writeToParcel(parcel, value);
        boolean flag = this.mChecked;
        parcel.writeInt((flag ? 1 : 0));
    }
}
