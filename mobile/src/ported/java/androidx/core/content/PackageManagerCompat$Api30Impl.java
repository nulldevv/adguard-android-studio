package androidx.core.content;

/** PackageManagerCompat.java */
class PackageManagerCompat$Api30Impl {
    private PackageManagerCompat$Api30Impl() {}

    public static boolean areUnusedAppRestrictionsEnabled(android.content.Context context) {
        android.content.pm.PackageManager packageManager = context.getPackageManager();
        boolean flag = packageManager.isAutoRevokeWhitelisted();
        return (flag ^ true);
    }
}
