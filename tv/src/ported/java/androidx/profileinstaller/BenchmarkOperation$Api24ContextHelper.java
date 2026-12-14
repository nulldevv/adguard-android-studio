package androidx.profileinstaller;

/** BenchmarkOperation.java */
class BenchmarkOperation$Api24ContextHelper {
    private BenchmarkOperation$Api24ContextHelper() {}

    public static java.io.File getDeviceProtectedCodeCacheDir(android.content.Context context) {
        android.content.Context context2 = context.createDeviceProtectedStorageContext();
        return context2.getCodeCacheDir();
    }
}
