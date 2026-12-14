package androidx.viewpager2.widget;

/** ViewPager2.java */
class ViewPager2$SavedState extends android.view.View.BaseSavedState {
    public static final android.os.Parcelable.Creator CREATOR;
    android.os.Parcelable mAdapterState;
    int mCurrentItem;
    int mRecyclerViewId;

    static {
        androidx.viewpager2.widget.ViewPager2$SavedState$1 item = new androidx.viewpager2.widget.ViewPager2$SavedState$1();
        CREATOR = item;
    }

    public ViewPager2$SavedState(android.os.Parcel parcel) {
        super(parcel);
        this.readValues(parcel, (ClassLoader) null);
    }

    public ViewPager2$SavedState(android.os.Parcel parcel, ClassLoader classLoader) {
        super(parcel, classLoader);
        this.readValues(parcel, classLoader);
    }

    public ViewPager2$SavedState(android.os.Parcelable parcelable) {
        super(parcelable);
    }

    private void readValues(android.os.Parcel parcel, ClassLoader classLoader) {
        int value = parcel.readInt();
        this.mRecyclerViewId = value;
        int value2 = parcel.readInt();
        this.mCurrentItem = value2;
        android.os.Parcelable parcelable = parcel.readParcelable(classLoader);
        this.mAdapterState = parcelable;
    }

    public void writeToParcel(android.os.Parcel parcel, int value) {
        super.writeToParcel(parcel, value);
        int value2 = this.mRecyclerViewId;
        parcel.writeInt(value2);
        int value3 = this.mCurrentItem;
        parcel.writeInt(value3);
        android.os.Parcelable parcelable = this.mAdapterState;
        parcel.writeParcelable(parcelable, value);
    }
}
