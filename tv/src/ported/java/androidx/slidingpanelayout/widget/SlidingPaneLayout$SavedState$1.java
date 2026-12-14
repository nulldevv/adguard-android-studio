package androidx.slidingpanelayout.widget;

/** SlidingPaneLayout.java */
class SlidingPaneLayout$SavedState$1 implements android.os.Parcelable.ClassLoaderCreator {
    public SlidingPaneLayout$SavedState$1() {}

    public androidx.slidingpanelayout.widget.SlidingPaneLayout$SavedState createFromParcelTyped(android.os.Parcel parcel) {
        return new androidx.slidingpanelayout.widget.SlidingPaneLayout$SavedState(parcel, (ClassLoader) null);
    }

    public androidx.slidingpanelayout.widget.SlidingPaneLayout$SavedState createFromParcelTyped(android.os.Parcel parcel, ClassLoader classLoader) {
        return new androidx.slidingpanelayout.widget.SlidingPaneLayout$SavedState(parcel, (ClassLoader) null);
    }

    public Object createFromParcel(android.os.Parcel parcel) {
        androidx.slidingpanelayout.widget.SlidingPaneLayout$SavedState savedState = this.createFromParcelTyped(parcel);
        return savedState;
    }

    public Object createFromParcel(android.os.Parcel parcel, ClassLoader classLoader) {
        androidx.slidingpanelayout.widget.SlidingPaneLayout$SavedState savedState = this.createFromParcelTyped(parcel, classLoader);
        return savedState;
    }

    public androidx.slidingpanelayout.widget.SlidingPaneLayout$SavedState[] newArrayTyped(int value) {
        return new androidx.slidingpanelayout.widget.SlidingPaneLayout$SavedState[value];
    }

    public Object[] newArray(int value) {
        androidx.slidingpanelayout.widget.SlidingPaneLayout$SavedState[] array = this.newArrayTyped(value);
        return array;
    }
}
