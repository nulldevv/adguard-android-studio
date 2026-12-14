package androidx.preference;

/** EditTextPreference.java */
class EditTextPreference$SavedState extends androidx.preference.Preference$BaseSavedState {
    public static final android.os.Parcelable.Creator CREATOR;
    String mText;

    static {
        androidx.preference.EditTextPreference$SavedState$1 item = new androidx.preference.EditTextPreference$SavedState$1();
        CREATOR = item;
    }

    public EditTextPreference$SavedState(android.os.Parcel parcel) {
        super(parcel);
        String text = parcel.readString();
        this.mText = text;
    }

    public EditTextPreference$SavedState(android.os.Parcelable parcelable) {
        super(parcelable);
    }

    public void writeToParcel(android.os.Parcel parcel, int value) {
        super.writeToParcel(parcel, value);
        String text = this.mText;
        parcel.writeString(text);
    }
}
