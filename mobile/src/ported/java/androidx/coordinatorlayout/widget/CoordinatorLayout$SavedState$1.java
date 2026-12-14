package androidx.coordinatorlayout.widget;

/** CoordinatorLayout.java */
final class CoordinatorLayout$SavedState$1 implements android.os.Parcelable.ClassLoaderCreator {
    public CoordinatorLayout$SavedState$1() {}

    public androidx.coordinatorlayout.widget.CoordinatorLayout$SavedState createFromParcelTyped(android.os.Parcel parcel) {
        return new androidx.coordinatorlayout.widget.CoordinatorLayout$SavedState(parcel, (ClassLoader) null);
    }

    public androidx.coordinatorlayout.widget.CoordinatorLayout$SavedState createFromParcelTyped(android.os.Parcel parcel, ClassLoader classLoader) {
        return new androidx.coordinatorlayout.widget.CoordinatorLayout$SavedState(parcel, classLoader);
    }

    public Object createFromParcel(android.os.Parcel parcel) {
        androidx.coordinatorlayout.widget.CoordinatorLayout$SavedState savedState = this.createFromParcelTyped(parcel);
        return savedState;
    }

    public Object createFromParcel(android.os.Parcel parcel, ClassLoader classLoader) {
        androidx.coordinatorlayout.widget.CoordinatorLayout$SavedState savedState = this.createFromParcelTyped(parcel, classLoader);
        return savedState;
    }

    public androidx.coordinatorlayout.widget.CoordinatorLayout$SavedState[] newArrayTyped(int value) {
        return new androidx.coordinatorlayout.widget.CoordinatorLayout$SavedState[value];
    }

    public Object[] newArray(int value) {
        androidx.coordinatorlayout.widget.CoordinatorLayout$SavedState[] array = this.newArrayTyped(value);
        return array;
    }
}
