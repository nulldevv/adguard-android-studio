package androidx.slidingpanelayout.widget;

/** SlidingPaneLayout.java */
class SlidingPaneLayout$SavedState extends androidx.customview.view.AbsSavedState {
    public static final android.os.Parcelable.Creator CREATOR;
    boolean isOpen;
    int mLockMode;

    static {
        androidx.slidingpanelayout.widget.SlidingPaneLayout$SavedState$1 item = new androidx.slidingpanelayout.widget.SlidingPaneLayout$SavedState$1();
        CREATOR = item;
    }

    public SlidingPaneLayout$SavedState(android.os.Parcel parcel, ClassLoader classLoader) {
        super(parcel, classLoader);
        int value = parcel.readInt();
        if (value == 0) {
            this.isOpen = false;
            int value2 = parcel.readInt();
            this.mLockMode = value2;
            return;
        }
        this.isOpen = true;
        int value3 = parcel.readInt();
        this.mLockMode = value3;
    }

    public SlidingPaneLayout$SavedState(android.os.Parcelable parcelable) {
        super(parcelable);
    }

    public void writeToParcel(android.os.Parcel parcel, int value) {
        super.writeToParcel(parcel, value);
        boolean flag = this.isOpen;
        parcel.writeInt((flag ? 1 : 0));
        int value2 = this.mLockMode;
        parcel.writeInt(value2);
    }
}
