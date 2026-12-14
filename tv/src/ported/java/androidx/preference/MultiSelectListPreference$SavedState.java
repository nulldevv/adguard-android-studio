package androidx.preference;

/** MultiSelectListPreference.java */
class MultiSelectListPreference$SavedState extends androidx.preference.Preference$BaseSavedState {
    public static final android.os.Parcelable.Creator CREATOR;
    java.util.Set mValues;

    static {
        androidx.preference.MultiSelectListPreference$SavedState$1 item = new androidx.preference.MultiSelectListPreference$SavedState$1();
        CREATOR = item;
    }

    public MultiSelectListPreference$SavedState(android.os.Parcel parcel) {
        super(parcel);
        int value = parcel.readInt();
        java.util.HashSet hashSet = new java.util.HashSet();
        this.mValues = hashSet;
        String[] array = new String[value];
        parcel.readStringArray(array);
        java.util.Set set = this.mValues;
        java.util.Collections.addAll((java.util.Collection) set, (Object[]) array);
    }

    public MultiSelectListPreference$SavedState(android.os.Parcelable parcelable) {
        super(parcelable);
    }

    public void writeToParcel(android.os.Parcel parcel, int value) {
        super.writeToParcel(parcel, value);
        java.util.Set set = this.mValues;
        int value2 = set.size();
        parcel.writeInt(value2);
        java.util.Set set2 = this.mValues;
        int value3 = set2.size();
        String[] array = new String[value3];
        Object[] array2 = set2.toArray((Object[]) array);
        String[] array3 = (String[]) array2;
        parcel.writeStringArray(array3);
    }
}
