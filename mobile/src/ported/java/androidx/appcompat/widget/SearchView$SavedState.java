package androidx.appcompat.widget;

/** SearchView.java */
class SearchView$SavedState extends androidx.customview.view.AbsSavedState {
    public static final android.os.Parcelable.Creator CREATOR;
    boolean isIconified;

    static {
        androidx.appcompat.widget.SearchView$SavedState$1 item = new androidx.appcompat.widget.SearchView$SavedState$1();
        CREATOR = item;
    }

    public SearchView$SavedState(android.os.Parcel parcel, ClassLoader classLoader) {
        super(parcel, classLoader);
        Object object = parcel.readValue((ClassLoader) null);
        Boolean item = (Boolean) object;
        boolean flag = item.booleanValue();
        this.isIconified = flag;
    }

    public SearchView$SavedState(android.os.Parcelable parcelable) {
        super(parcelable);
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SearchView.SavedState{");
        int value = System.identityHashCode((Object) this);
        String text = Integer.toHexString(value);
        stringBuilder.append(text);
        stringBuilder.append(" isIconified=");
        boolean flag = this.isIconified;
        stringBuilder.append(flag);
        stringBuilder.append("}");
        return stringBuilder.toString();
    }

    public void writeToParcel(android.os.Parcel parcel, int value) {
        super.writeToParcel(parcel, value);
        boolean flag = this.isIconified;
        Boolean item = Boolean.valueOf(flag);
        parcel.writeValue((Object) item);
    }
}
