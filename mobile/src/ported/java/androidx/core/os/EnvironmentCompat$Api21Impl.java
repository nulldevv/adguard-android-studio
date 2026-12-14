package androidx.core.os;

/** EnvironmentCompat.java */
class EnvironmentCompat$Api21Impl {
    private EnvironmentCompat$Api21Impl() {}

    public static String getExternalStorageState(java.io.File file) {
        return android.os.Environment.getExternalStorageState(file);
    }
}
