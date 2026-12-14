package androidx.recyclerview.widget;

/** StaggeredGridLayoutManager.java */
final class StaggeredGridLayoutManager$SavedState$1 implements android.os.Parcelable.Creator {
    public StaggeredGridLayoutManager$SavedState$1() {}

    public androidx.recyclerview.widget.StaggeredGridLayoutManager$SavedState createFromParcelTyped(android.os.Parcel parcel) {
        return new androidx.recyclerview.widget.StaggeredGridLayoutManager$SavedState(parcel);
    }

    public Object createFromParcel(android.os.Parcel parcel) {
        androidx.recyclerview.widget.StaggeredGridLayoutManager$SavedState savedState = this.createFromParcelTyped(parcel);
        return savedState;
    }

    public androidx.recyclerview.widget.StaggeredGridLayoutManager$SavedState[] newArrayTyped(int value) {
        return new androidx.recyclerview.widget.StaggeredGridLayoutManager$SavedState[value];
    }

    public Object[] newArray(int value) {
        androidx.recyclerview.widget.StaggeredGridLayoutManager$SavedState[] array = this.newArrayTyped(value);
        return array;
    }
}
