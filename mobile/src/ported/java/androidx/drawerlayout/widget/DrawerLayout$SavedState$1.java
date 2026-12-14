package androidx.drawerlayout.widget;

/** DrawerLayout.java */
class DrawerLayout$SavedState$1 implements android.os.Parcelable.ClassLoaderCreator {
    public DrawerLayout$SavedState$1() {}

    public androidx.drawerlayout.widget.DrawerLayout$SavedState createFromParcelTyped(android.os.Parcel parcel) {
        return new androidx.drawerlayout.widget.DrawerLayout$SavedState(parcel, (ClassLoader) null);
    }

    public androidx.drawerlayout.widget.DrawerLayout$SavedState createFromParcelTyped(android.os.Parcel parcel, ClassLoader classLoader) {
        return new androidx.drawerlayout.widget.DrawerLayout$SavedState(parcel, classLoader);
    }

    public Object createFromParcel(android.os.Parcel parcel) {
        androidx.drawerlayout.widget.DrawerLayout$SavedState savedState = this.createFromParcelTyped(parcel);
        return savedState;
    }

    public Object createFromParcel(android.os.Parcel parcel, ClassLoader classLoader) {
        androidx.drawerlayout.widget.DrawerLayout$SavedState savedState = this.createFromParcelTyped(parcel, classLoader);
        return savedState;
    }

    public androidx.drawerlayout.widget.DrawerLayout$SavedState[] newArrayTyped(int value) {
        return new androidx.drawerlayout.widget.DrawerLayout$SavedState[value];
    }

    public Object[] newArray(int value) {
        androidx.drawerlayout.widget.DrawerLayout$SavedState[] array = this.newArrayTyped(value);
        return array;
    }
}
