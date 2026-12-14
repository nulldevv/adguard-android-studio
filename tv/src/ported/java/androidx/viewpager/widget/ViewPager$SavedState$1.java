package androidx.viewpager.widget;

/** ViewPager.java */
final class ViewPager$SavedState$1 implements android.os.Parcelable.ClassLoaderCreator {
    public ViewPager$SavedState$1() {}

    public androidx.viewpager.widget.ViewPager$SavedState createFromParcelTyped(android.os.Parcel parcel) {
        return new androidx.viewpager.widget.ViewPager$SavedState(parcel, (ClassLoader) null);
    }

    public androidx.viewpager.widget.ViewPager$SavedState createFromParcelTyped(android.os.Parcel parcel, ClassLoader classLoader) {
        return new androidx.viewpager.widget.ViewPager$SavedState(parcel, classLoader);
    }

    public Object createFromParcel(android.os.Parcel parcel) {
        androidx.viewpager.widget.ViewPager$SavedState savedState = this.createFromParcelTyped(parcel);
        return savedState;
    }

    public Object createFromParcel(android.os.Parcel parcel, ClassLoader classLoader) {
        androidx.viewpager.widget.ViewPager$SavedState savedState = this.createFromParcelTyped(parcel, classLoader);
        return savedState;
    }

    public androidx.viewpager.widget.ViewPager$SavedState[] newArrayTyped(int value) {
        return new androidx.viewpager.widget.ViewPager$SavedState[value];
    }

    public Object[] newArray(int value) {
        androidx.viewpager.widget.ViewPager$SavedState[] array = this.newArrayTyped(value);
        return array;
    }
}
