package androidx.appcompat.app;

/** AppCompatDelegateImpl.java */
class AppCompatDelegateImpl$PanelFeatureState$SavedState$1 implements android.os.Parcelable.ClassLoaderCreator {
    public AppCompatDelegateImpl$PanelFeatureState$SavedState$1() {}

    public androidx.appcompat.app.AppCompatDelegateImpl$PanelFeatureState$SavedState createFromParcelTyped(android.os.Parcel parcel) {
        return androidx.appcompat.app.AppCompatDelegateImpl$PanelFeatureState$SavedState.readFromParcel(parcel, (ClassLoader) null);
    }

    public androidx.appcompat.app.AppCompatDelegateImpl$PanelFeatureState$SavedState createFromParcelTyped(android.os.Parcel parcel, ClassLoader classLoader) {
        return androidx.appcompat.app.AppCompatDelegateImpl$PanelFeatureState$SavedState.readFromParcel(parcel, classLoader);
    }

    public Object createFromParcel(android.os.Parcel parcel) {
        androidx.appcompat.app.AppCompatDelegateImpl$PanelFeatureState$SavedState savedState = this.createFromParcelTyped(parcel);
        return savedState;
    }

    public Object createFromParcel(android.os.Parcel parcel, ClassLoader classLoader) {
        androidx.appcompat.app.AppCompatDelegateImpl$PanelFeatureState$SavedState savedState = this.createFromParcelTyped(parcel, classLoader);
        return savedState;
    }

    public androidx.appcompat.app.AppCompatDelegateImpl$PanelFeatureState$SavedState[] newArrayTyped(int value) {
        return new androidx.appcompat.app.AppCompatDelegateImpl$PanelFeatureState$SavedState[value];
    }

    public Object[] newArray(int value) {
        androidx.appcompat.app.AppCompatDelegateImpl$PanelFeatureState$SavedState[] array = this.newArrayTyped(value);
        return array;
    }
}
