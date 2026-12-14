package androidx.appcompat.widget;

/** SearchView.java */
class SearchView$SavedState$1 implements android.os.Parcelable.ClassLoaderCreator {
    public SearchView$SavedState$1() {}

    public androidx.appcompat.widget.SearchView$SavedState createFromParcelTyped(android.os.Parcel parcel) {
        return new androidx.appcompat.widget.SearchView$SavedState(parcel, (ClassLoader) null);
    }

    public androidx.appcompat.widget.SearchView$SavedState createFromParcelTyped(android.os.Parcel parcel, ClassLoader classLoader) {
        return new androidx.appcompat.widget.SearchView$SavedState(parcel, classLoader);
    }

    public Object createFromParcel(android.os.Parcel parcel) {
        androidx.appcompat.widget.SearchView$SavedState savedState = this.createFromParcelTyped(parcel);
        return savedState;
    }

    public Object createFromParcel(android.os.Parcel parcel, ClassLoader classLoader) {
        androidx.appcompat.widget.SearchView$SavedState savedState = this.createFromParcelTyped(parcel, classLoader);
        return savedState;
    }

    public androidx.appcompat.widget.SearchView$SavedState[] newArrayTyped(int value) {
        return new androidx.appcompat.widget.SearchView$SavedState[value];
    }

    public Object[] newArray(int value) {
        androidx.appcompat.widget.SearchView$SavedState[] array = this.newArrayTyped(value);
        return array;
    }
}
