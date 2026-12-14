package androidx.appcompat.app;

/** AppCompatDelegateImpl.java */
class AppCompatDelegateImpl$PanelFeatureState$SavedState implements android.os.Parcelable {
    public static final android.os.Parcelable.Creator CREATOR;
    int featureId;
    boolean isOpen;
    android.os.Bundle menuState;

    static {
        androidx.appcompat.app.AppCompatDelegateImpl$PanelFeatureState$SavedState$1 item = new androidx.appcompat.app.AppCompatDelegateImpl$PanelFeatureState$SavedState$1();
        CREATOR = item;
    }

    public AppCompatDelegateImpl$PanelFeatureState$SavedState() {}

    public static androidx.appcompat.app.AppCompatDelegateImpl$PanelFeatureState$SavedState readFromParcel(android.os.Parcel parcel, ClassLoader classLoader) {
        androidx.appcompat.app.AppCompatDelegateImpl$PanelFeatureState$SavedState savedState = new androidx.appcompat.app.AppCompatDelegateImpl$PanelFeatureState$SavedState();
        int value = parcel.readInt();
        savedState.featureId = value;
        int value2 = parcel.readInt();
        if (value2 != 1) {
            savedState.isOpen = false;
            if (0 == 0) {
                return savedState;
            }
            android.os.Bundle bundle = parcel.readBundle(classLoader);
            savedState.menuState = bundle;
            return savedState;
        }
        savedState.isOpen = true;
        if (1 == 0) {
            return savedState;
        }
        android.os.Bundle bundle2 = parcel.readBundle(classLoader);
        savedState.menuState = bundle2;
        return savedState;
    }

    public int describeContents() {
        return 0;
    }

    public void writeToParcel(android.os.Parcel parcel, int value) {
        int value2 = this.featureId;
        parcel.writeInt(value2);
        boolean flag = this.isOpen;
        parcel.writeInt((flag ? 1 : 0));
        boolean flag2 = this.isOpen;
        if (!flag2) {
            return;
        }
        android.os.Bundle bundle = this.menuState;
        parcel.writeBundle(bundle);
    }
}
