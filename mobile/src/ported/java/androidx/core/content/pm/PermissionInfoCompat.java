package androidx.core.content.pm;

/** PermissionInfoCompat.java */
public final class PermissionInfoCompat {
    private PermissionInfoCompat() {}

    public static int getProtection(android.content.pm.PermissionInfo permissionInfo) {
        return androidx.core.content.pm.PermissionInfoCompat$Api28Impl.getProtection(permissionInfo);
    }

    public static int getProtectionFlags(android.content.pm.PermissionInfo permissionInfo) {
        return androidx.core.content.pm.PermissionInfoCompat$Api28Impl.getProtectionFlags(permissionInfo);
    }
}
