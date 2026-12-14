package androidx.core.os;

/** ParcelCompat.java */
class ParcelCompat$Api30Impl {
    private ParcelCompat$Api30Impl() {}

    public static android.os.Parcelable.Creator readParcelableCreator(android.os.Parcel parcel, ClassLoader classLoader) {
        return parcel.readParcelableCreator(classLoader);
    }
}
