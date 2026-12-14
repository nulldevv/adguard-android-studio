package androidx.core.os;

/** BundleCompat.java */
public final class BundleCompat {
    private BundleCompat() {}

    public static android.os.IBinder getBinder(android.os.Bundle bundle, String text) {
        return bundle.getBinder(text);
    }

    public static Object getParcelable(android.os.Bundle bundle, String text, Class type) {
        int value = android.os.Build.VERSION.SDK_INT;
        if (value < 34) {
            android.os.Parcelable parcelable = bundle.getParcelable(text);
            boolean flag = type.isInstance((Object) parcelable);
            if (!flag) {
                return null;
            }
            return parcelable;
        }
        return androidx.core.os.BundleCompat$Api33Impl.getParcelable(bundle, text, type);
    }

    public static android.os.Parcelable[] getParcelableArray(android.os.Bundle bundle, String text, Class type) {
        int value = android.os.Build.VERSION.SDK_INT;
        if (value < 34) {
            return bundle.getParcelableArray(text);
        }
        Object[] array = androidx.core.os.BundleCompat$Api33Impl.getParcelableArray(bundle, text, type);
        return (android.os.Parcelable[]) array;
    }

    public static java.util.ArrayList getParcelableArrayList(android.os.Bundle bundle, String text, Class type) {
        int value = android.os.Build.VERSION.SDK_INT;
        if (value < 34) {
            return bundle.getParcelableArrayList(text);
        }
        return androidx.core.os.BundleCompat$Api33Impl.getParcelableArrayList(bundle, text, type);
    }

    public static java.io.Serializable getSerializable(android.os.Bundle bundle, String text, Class type) {
        int value = android.os.Build.VERSION.SDK_INT;
        if (value < 34) {
            java.io.Serializable serializable = bundle.getSerializable(text);
            boolean flag = type.isInstance((Object) serializable);
            if (!flag) {
                return null;
            }
            return serializable;
        }
        return androidx.core.os.BundleCompat$Api33Impl.getSerializable(bundle, text, type);
    }

    public static android.util.SparseArray getSparseParcelableArray(android.os.Bundle bundle, String text, Class type) {
        int value = android.os.Build.VERSION.SDK_INT;
        if (value < 34) {
            return bundle.getSparseParcelableArray(text);
        }
        return androidx.core.os.BundleCompat$Api33Impl.getSparseParcelableArray(bundle, text, type);
    }

    public static void putBinder(android.os.Bundle bundle, String text, android.os.IBinder iBinder) {
        bundle.putBinder(text, iBinder);
    }
}
