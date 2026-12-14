package androidx.core.content.pm;

/** PackageInfoCompat.java */
class PackageInfoCompat$Api28Impl {
    private PackageInfoCompat$Api28Impl() {}

    public static android.content.pm.Signature[] getApkContentsSigners(android.content.pm.SigningInfo signingInfo) {
        return signingInfo.getApkContentsSigners();
    }

    public static long getLongVersionCode(android.content.pm.PackageInfo packageInfo) {
        return packageInfo.getLongVersionCode();
    }

    public static android.content.pm.Signature[] getSigningCertificateHistory(android.content.pm.SigningInfo signingInfo) {
        return signingInfo.getSigningCertificateHistory();
    }

    public static boolean hasMultipleSigners(android.content.pm.SigningInfo signingInfo) {
        return signingInfo.hasMultipleSigners();
    }

    public static boolean hasSigningCertificate(android.content.pm.PackageManager packageManager, String text, byte[] array, int value) {
        return packageManager.hasSigningCertificate(text, array, value);
    }
}
