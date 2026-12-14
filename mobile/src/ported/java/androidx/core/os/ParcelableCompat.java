package androidx.core.os;

/** ParcelableCompat.java */
public final class ParcelableCompat {
    private ParcelableCompat() {}

    public static android.os.Parcelable.Creator newCreator(androidx.core.os.ParcelableCompatCreatorCallbacks parcelableCompatCreatorCallbacks) {
        androidx.core.os.ParcelableCompat$ParcelableCompatCreatorHoneycombMR2 parcelableCompatCreatorHoneycombMR2 = new androidx.core.os.ParcelableCompat$ParcelableCompatCreatorHoneycombMR2(parcelableCompatCreatorCallbacks);
        return parcelableCompatCreatorHoneycombMR2;
    }
}
