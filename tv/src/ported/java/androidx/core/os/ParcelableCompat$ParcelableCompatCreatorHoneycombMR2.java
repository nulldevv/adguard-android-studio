package androidx.core.os;

/** ParcelableCompat.java */
class ParcelableCompat$ParcelableCompatCreatorHoneycombMR2 implements android.os.Parcelable.ClassLoaderCreator {
    private final androidx.core.os.ParcelableCompatCreatorCallbacks mCallbacks;

    public ParcelableCompat$ParcelableCompatCreatorHoneycombMR2(androidx.core.os.ParcelableCompatCreatorCallbacks parcelableCompatCreatorCallbacks) {
        this.mCallbacks = parcelableCompatCreatorCallbacks;
    }

    public Object createFromParcel(android.os.Parcel parcel) {
        androidx.core.os.ParcelableCompatCreatorCallbacks parcelableCompatCreatorCallbacks = this.mCallbacks;
        return parcelableCompatCreatorCallbacks.createFromParcel(parcel, (ClassLoader) null);
    }

    public Object createFromParcel(android.os.Parcel parcel, ClassLoader classLoader) {
        androidx.core.os.ParcelableCompatCreatorCallbacks parcelableCompatCreatorCallbacks = this.mCallbacks;
        return parcelableCompatCreatorCallbacks.createFromParcel(parcel, classLoader);
    }

    public Object[] newArray(int value) {
        androidx.core.os.ParcelableCompatCreatorCallbacks parcelableCompatCreatorCallbacks = this.mCallbacks;
        return parcelableCompatCreatorCallbacks.newArray(value);
    }
}
