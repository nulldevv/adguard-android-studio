package androidx.preference;

/** ListPreference.java */
class ListPreference$SavedState extends androidx.preference.Preference$BaseSavedState {
    public static final android.os.Parcelable.Creator CREATOR;
    String mValue;

    static {
        androidx.preference.ListPreference$SavedState$1 item = new androidx.preference.ListPreference$SavedState$1();
        CREATOR = item;
    }

    public ListPreference$SavedState(android.os.Parcel parcel) {
        super(parcel);
        String text = parcel.readString();
        this.mValue = text;
    }

    public ListPreference$SavedState(android.os.Parcelable parcelable) {
        super(parcelable);
    }

    public void writeToParcel(android.os.Parcel parcel, int value) {
        super.writeToParcel(parcel, value);
        String text = this.mValue;
        parcel.writeString(text);
    }
}
