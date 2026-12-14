package androidx.core.widget;

/** NestedScrollView.java */
class NestedScrollView$SavedState extends android.view.View.BaseSavedState {
    public static final android.os.Parcelable.Creator CREATOR;
    public int scrollPosition;

    static {
        androidx.core.widget.NestedScrollView$SavedState$1 item = new androidx.core.widget.NestedScrollView$SavedState$1();
        CREATOR = item;
    }

    public NestedScrollView$SavedState(android.os.Parcel parcel) {
        super(parcel);
        int value = parcel.readInt();
        this.scrollPosition = value;
    }

    public NestedScrollView$SavedState(android.os.Parcelable parcelable) {
        super(parcelable);
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("HorizontalScrollView.SavedState{");
        int value = System.identityHashCode((Object) this);
        String text = Integer.toHexString(value);
        stringBuilder.append(text);
        stringBuilder.append(" scrollPosition=");
        int value2 = this.scrollPosition;
        stringBuilder.append(value2);
        stringBuilder.append("}");
        return stringBuilder.toString();
    }

    public void writeToParcel(android.os.Parcel parcel, int value) {
        super.writeToParcel(parcel, value);
        int value2 = this.scrollPosition;
        parcel.writeInt(value2);
    }
}
