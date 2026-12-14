package androidx.core.os;

/** BundleCompat.java */
class BundleCompat$Api33Impl {
    private BundleCompat$Api33Impl() {}

    public static Object getParcelable(android.os.Bundle bundle, String text, Class type) {
        return bundle.getParcelable(text, type);
    }

    public static Object[] getParcelableArray(android.os.Bundle bundle, String text, Class type) {
        return bundle.getParcelableArray(text, type);
    }

    public static java.util.ArrayList getParcelableArrayList(android.os.Bundle bundle, String text, Class type) {
        return bundle.getParcelableArrayList(text, type);
    }

    public static java.io.Serializable getSerializable(android.os.Bundle bundle, String text, Class type) {
        return bundle.getSerializable(text, type);
    }

    public static android.util.SparseArray getSparseParcelableArray(android.os.Bundle bundle, String text, Class type) {
        return bundle.getSparseParcelableArray(text, type);
    }
}
