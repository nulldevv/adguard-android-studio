package androidx.appcompat.widget;

/** Toolbar.java */
class Toolbar$SavedState$1 implements android.os.Parcelable.ClassLoaderCreator {
    public Toolbar$SavedState$1() {}

    public androidx.appcompat.widget.Toolbar$SavedState createFromParcelTyped(android.os.Parcel parcel) {
        return new androidx.appcompat.widget.Toolbar$SavedState(parcel, (ClassLoader) null);
    }

    public androidx.appcompat.widget.Toolbar$SavedState createFromParcelTyped(android.os.Parcel parcel, ClassLoader classLoader) {
        return new androidx.appcompat.widget.Toolbar$SavedState(parcel, classLoader);
    }

    public Object createFromParcel(android.os.Parcel parcel) {
        androidx.appcompat.widget.Toolbar$SavedState savedState = this.createFromParcelTyped(parcel);
        return savedState;
    }

    public Object createFromParcel(android.os.Parcel parcel, ClassLoader classLoader) {
        androidx.appcompat.widget.Toolbar$SavedState savedState = this.createFromParcelTyped(parcel, classLoader);
        return savedState;
    }

    public androidx.appcompat.widget.Toolbar$SavedState[] newArrayTyped(int value) {
        return new androidx.appcompat.widget.Toolbar$SavedState[value];
    }

    public Object[] newArray(int value) {
        androidx.appcompat.widget.Toolbar$SavedState[] array = this.newArrayTyped(value);
        return array;
    }
}
