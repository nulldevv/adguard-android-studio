package androidx.recyclerview.widget;

/** LinearLayoutManager.java */
final class LinearLayoutManager$SavedState$1 implements android.os.Parcelable.Creator {
    public LinearLayoutManager$SavedState$1() {}

    public androidx.recyclerview.widget.LinearLayoutManager$SavedState createFromParcelTyped(android.os.Parcel parcel) {
        return new androidx.recyclerview.widget.LinearLayoutManager$SavedState(parcel);
    }

    public Object createFromParcel(android.os.Parcel parcel) {
        androidx.recyclerview.widget.LinearLayoutManager$SavedState savedState = this.createFromParcelTyped(parcel);
        return savedState;
    }

    public androidx.recyclerview.widget.LinearLayoutManager$SavedState[] newArrayTyped(int value) {
        return new androidx.recyclerview.widget.LinearLayoutManager$SavedState[value];
    }

    public Object[] newArray(int value) {
        androidx.recyclerview.widget.LinearLayoutManager$SavedState[] array = this.newArrayTyped(value);
        return array;
    }
}
