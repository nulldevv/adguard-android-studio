package androidx.preference;

/** Preference.java */
class Preference$BaseSavedState$1 implements android.os.Parcelable.Creator {
    public Preference$BaseSavedState$1() {}

    public androidx.preference.Preference$BaseSavedState createFromParcelTyped(android.os.Parcel parcel) {
        return new androidx.preference.Preference$BaseSavedState(parcel);
    }

    public Object createFromParcel(android.os.Parcel parcel) {
        androidx.preference.Preference$BaseSavedState baseSavedState = this.createFromParcelTyped(parcel);
        return baseSavedState;
    }

    public androidx.preference.Preference$BaseSavedState[] newArrayTyped(int value) {
        return new androidx.preference.Preference$BaseSavedState[value];
    }

    public Object[] newArray(int value) {
        androidx.preference.Preference$BaseSavedState[] array = this.newArrayTyped(value);
        return array;
    }
}
