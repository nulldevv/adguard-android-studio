package androidx.browser.trusted;

/** PackageIdentityUtils.java */
interface PackageIdentityUtils$SignaturesCompat {
    java.util.List getFingerprintsForPackage(String text, android.content.pm.PackageManager packageManager);

    boolean packageMatchesToken(String text, android.content.pm.PackageManager packageManager, androidx.browser.trusted.TokenContents tokenContents);
}
