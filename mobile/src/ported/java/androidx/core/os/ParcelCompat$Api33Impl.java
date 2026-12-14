package androidx.core.os;

/** ParcelCompat.java */
class ParcelCompat$Api33Impl {
    private ParcelCompat$Api33Impl() {}

    public static Object[] readArray(android.os.Parcel parcel, ClassLoader classLoader, Class type) {
        return parcel.readArray(classLoader, type);
    }

    public static java.util.ArrayList readArrayList(android.os.Parcel parcel, ClassLoader classLoader, Class type) {
        return parcel.readArrayList(classLoader, type);
    }

    public static java.util.HashMap readHashMap(android.os.Parcel parcel, ClassLoader classLoader, Class type, Class type2) {
        return parcel.readHashMap(classLoader, type, type2);
    }

    public static void readList(android.os.Parcel parcel, java.util.List list, ClassLoader classLoader, Class type) {
        parcel.readList(list, classLoader, type);
    }

    public static void readMap(android.os.Parcel parcel, java.util.Map map, ClassLoader classLoader, Class type, Class type2) {
        parcel.readMap(map, classLoader, type, type2);
    }

    public static android.os.Parcelable readParcelable(android.os.Parcel parcel, ClassLoader classLoader, Class type) {
        Object object = parcel.readParcelable(classLoader, type);
        return (android.os.Parcelable) object;
    }

    public static Object[] readParcelableArray(android.os.Parcel parcel, ClassLoader classLoader, Class type) {
        return parcel.readParcelableArray(classLoader, type);
    }

    public static android.os.Parcelable.Creator readParcelableCreator(android.os.Parcel parcel, ClassLoader classLoader, Class type) {
        return parcel.readParcelableCreator(classLoader, type);
    }

    public static java.util.List readParcelableList(android.os.Parcel parcel, java.util.List list, ClassLoader classLoader, Class type) {
        return parcel.readParcelableList(list, classLoader, type);
    }

    public static java.io.Serializable readSerializable(android.os.Parcel parcel, ClassLoader classLoader, Class type) {
        Object object = parcel.readSerializable(classLoader, type);
        return (java.io.Serializable) object;
    }

    public static android.util.SparseArray readSparseArray(android.os.Parcel parcel, ClassLoader classLoader, Class type) {
        return parcel.readSparseArray(classLoader, type);
    }
}
