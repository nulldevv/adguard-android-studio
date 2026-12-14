package androidx.fragment.app;

/** FragmentTabHost.java */
class FragmentTabHost$SavedState extends android.view.View.BaseSavedState {
    public static final android.os.Parcelable.Creator CREATOR;
    String curTab;

    static {
        androidx.fragment.app.FragmentTabHost$SavedState$1 item = new androidx.fragment.app.FragmentTabHost$SavedState$1();
        CREATOR = item;
    }

    public FragmentTabHost$SavedState(android.os.Parcel parcel) {
        super(parcel);
        String text = parcel.readString();
        this.curTab = text;
    }

    public FragmentTabHost$SavedState(android.os.Parcelable parcelable) {
        super(parcelable);
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("FragmentTabHost.SavedState{");
        int value = System.identityHashCode((Object) this);
        String text = Integer.toHexString(value);
        stringBuilder.append(text);
        stringBuilder.append(" curTab=");
        String text2 = this.curTab;
        stringBuilder.append(text2);
        stringBuilder.append("}");
        return stringBuilder.toString();
    }

    public void writeToParcel(android.os.Parcel parcel, int value) {
        super.writeToParcel(parcel, value);
        String text = this.curTab;
        parcel.writeString(text);
    }
}
