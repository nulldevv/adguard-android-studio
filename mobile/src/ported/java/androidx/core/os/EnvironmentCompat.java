package androidx.core.os;

/** EnvironmentCompat.java */
public final class EnvironmentCompat {
    public static final String MEDIA_UNKNOWN = "unknown";

    private EnvironmentCompat() {}

    public static String getStorageState(java.io.File file) {
        return androidx.core.os.EnvironmentCompat$Api21Impl.getExternalStorageState(file);
    }
}
