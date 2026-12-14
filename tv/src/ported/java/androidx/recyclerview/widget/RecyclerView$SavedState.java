package androidx.recyclerview.widget;

/** RecyclerView.java */
public class RecyclerView$SavedState extends androidx.customview.view.AbsSavedState {
    public static final android.os.Parcelable.Creator CREATOR;
    android.os.Parcelable mLayoutState;

    static {
        androidx.recyclerview.widget.RecyclerView$SavedState$1 item = new androidx.recyclerview.widget.RecyclerView$SavedState$1();
        CREATOR = item;
    }

    public RecyclerView$SavedState(android.os.Parcel parcel, ClassLoader classLoader) {
        super(parcel, classLoader);
        if (classLoader == null) {
            Class type = androidx.recyclerview.widget.RecyclerView$LayoutManager.class;
            ClassLoader classLoader2 = type.getClassLoader();
            android.os.Parcelable parcelable = parcel.readParcelable(classLoader2);
            this.mLayoutState = parcelable;
            return;
        }
        android.os.Parcelable parcelable2 = parcel.readParcelable(classLoader);
        this.mLayoutState = parcelable2;
    }

    public RecyclerView$SavedState(android.os.Parcelable parcelable) {
        super(parcelable);
    }

    public void copyFrom(androidx.recyclerview.widget.RecyclerView$SavedState savedState) {
        android.os.Parcelable parcelable = savedState.mLayoutState;
        this.mLayoutState = parcelable;
    }

    public void writeToParcel(android.os.Parcel parcel, int value) {
        super.writeToParcel(parcel, value);
        android.os.Parcelable parcelable = this.mLayoutState;
        parcel.writeParcelable(parcelable, 0);
    }
}
