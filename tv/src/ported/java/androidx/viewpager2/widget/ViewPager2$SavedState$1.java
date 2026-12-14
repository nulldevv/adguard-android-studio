package androidx.viewpager2.widget;

/** ViewPager2.java */
final class ViewPager2$SavedState$1 implements android.os.Parcelable.ClassLoaderCreator {
    public ViewPager2$SavedState$1() {}

    public androidx.viewpager2.widget.ViewPager2$SavedState createFromParcelTyped(android.os.Parcel parcel) {
        return this.createFromParcelTyped(parcel, (ClassLoader) null);
    }

    public androidx.viewpager2.widget.ViewPager2$SavedState createFromParcelTyped(android.os.Parcel parcel, ClassLoader classLoader) {
        return new androidx.viewpager2.widget.ViewPager2$SavedState(parcel, classLoader);
    }

    public Object createFromParcel(android.os.Parcel parcel) {
        androidx.viewpager2.widget.ViewPager2$SavedState savedState = this.createFromParcelTyped(parcel);
        return savedState;
    }

    public Object createFromParcel(android.os.Parcel parcel, ClassLoader classLoader) {
        androidx.viewpager2.widget.ViewPager2$SavedState savedState = this.createFromParcelTyped(parcel, classLoader);
        return savedState;
    }

    public androidx.viewpager2.widget.ViewPager2$SavedState[] newArrayTyped(int value) {
        return new androidx.viewpager2.widget.ViewPager2$SavedState[value];
    }

    public Object[] newArray(int value) {
        androidx.viewpager2.widget.ViewPager2$SavedState[] array = this.newArrayTyped(value);
        return array;
    }
}
