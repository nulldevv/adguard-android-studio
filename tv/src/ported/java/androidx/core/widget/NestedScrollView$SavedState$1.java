package androidx.core.widget;

/** NestedScrollView.java */
class NestedScrollView$SavedState$1 implements android.os.Parcelable.Creator {
    public NestedScrollView$SavedState$1() {}

    public androidx.core.widget.NestedScrollView$SavedState createFromParcelTyped(android.os.Parcel parcel) {
        return new androidx.core.widget.NestedScrollView$SavedState(parcel);
    }

    public Object createFromParcel(android.os.Parcel parcel) {
        androidx.core.widget.NestedScrollView$SavedState savedState = this.createFromParcelTyped(parcel);
        return savedState;
    }

    public androidx.core.widget.NestedScrollView$SavedState[] newArrayTyped(int value) {
        return new androidx.core.widget.NestedScrollView$SavedState[value];
    }

    public Object[] newArray(int value) {
        androidx.core.widget.NestedScrollView$SavedState[] array = this.newArrayTyped(value);
        return array;
    }
}
