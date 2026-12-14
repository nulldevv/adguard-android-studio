package androidx.recyclerview.widget;

/** RecyclerView.java */
final class RecyclerView$SavedState$1 implements android.os.Parcelable.ClassLoaderCreator {
    public RecyclerView$SavedState$1() {}

    public androidx.recyclerview.widget.RecyclerView$SavedState createFromParcelTyped(android.os.Parcel parcel) {
        return new androidx.recyclerview.widget.RecyclerView$SavedState(parcel, (ClassLoader) null);
    }

    public androidx.recyclerview.widget.RecyclerView$SavedState createFromParcelTyped(android.os.Parcel parcel, ClassLoader classLoader) {
        return new androidx.recyclerview.widget.RecyclerView$SavedState(parcel, classLoader);
    }

    public Object createFromParcel(android.os.Parcel parcel) {
        androidx.recyclerview.widget.RecyclerView$SavedState savedState = this.createFromParcelTyped(parcel);
        return savedState;
    }

    public Object createFromParcel(android.os.Parcel parcel, ClassLoader classLoader) {
        androidx.recyclerview.widget.RecyclerView$SavedState savedState = this.createFromParcelTyped(parcel, classLoader);
        return savedState;
    }

    public androidx.recyclerview.widget.RecyclerView$SavedState[] newArrayTyped(int value) {
        return new androidx.recyclerview.widget.RecyclerView$SavedState[value];
    }

    public Object[] newArray(int value) {
        androidx.recyclerview.widget.RecyclerView$SavedState[] array = this.newArrayTyped(value);
        return array;
    }
}
