package lowered.androidx.browser.trusted;

/** PackageIdentityUtils.java (androidx.browser.trusted.PackageIdentityUtils$Api28Implementation) */
public final class PackageIdentityUtils$Api28Implementation {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** getFingerprintsForPackage(Ljava/lang/String;Landroid/content/pm/PackageManager;)Ljava/util/List; */
    public static Object getFingerprintsForPackage(Object self, Object arg1, Object arg2) throws Throwable {
        Object o1 = null, o2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0x8000000;
                    arg1 = ((api.android.content.pm.PackageManager) arg2).getPackageInfo(arg1, i0);
                    arg2 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) arg2).$init();
                    arg1 = ((api.android.content.pm.PackageInfo) arg1).signingInfo;
                    i0 = ((api.android.content.pm.SigningInfo) arg1).hasMultipleSigners();
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 4; continue; }
                case 1:
                    arg1 = ((api.android.content.pm.SigningInfo) arg1).getApkContentsSigners();
                    i0 = java.lang.reflect.Array.getLength(arg1);
                case 2:
                    if (i1 >= i0) { block = 5; continue; }
                case 3:
                    o2 = ((Object[]) arg1)[i1];
                    o2 = api.androidx.browser.trusted.PackageIdentityUtils.getCertificateSHA256Fingerprint(o2);
                    ((api.java.util.List) arg2).add(o2);
                    i1 = i1 + 1;
                    block = 2; continue;
                case 4:
                    arg1 = ((api.android.content.pm.SigningInfo) arg1).getSigningCertificateHistory();
                    arg1 = ((Object[]) arg1)[i1];
                    arg1 = api.androidx.browser.trusted.PackageIdentityUtils.getCertificateSHA256Fingerprint(arg1);
                    ((api.java.util.List) arg2).add(arg1);
                case 5:
                    return arg2;
            }
        }
    }

    /** packageMatchesToken(Ljava/lang/String;Landroid/content/pm/PackageManager;Landroidx/browser/trusted/TokenContents;)Z */
    public static int packageMatchesToken(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.browser.trusted.TokenContents) arg3).getPackageName();
                    i0 = ((api.java.lang.String) o0).$equals(arg1);
                    i1 = 0;
                    o1 = null;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    return i1;
                case 2:
                    o0 = ((api.androidx.browser.trusted.PackageIdentityUtils$Api28Implementation) self).getFingerprintsForPackage(arg1, arg2);
                    if (o0 != null) { block = 4; continue; }
                case 3:
                    return i1;
                case 4:
                    i2 = ((api.java.util.List) o0).size();
                    i3 = 1;
                    if (i2 != i3) { block = 6; continue; }
                case 5:
                    arg3 = ((api.androidx.browser.trusted.TokenContents) arg3).getFingerprint(i1);
                    iA1 = ((api.android.content.pm.PackageManager) arg2).hasSigningCertificate(arg1, arg3, i3);
                    return iA1;
                case 6:
                    arg1 = api.androidx.browser.trusted.TokenContents.create(arg1, o0);
                    iA1 = ((api.androidx.browser.trusted.TokenContents) arg3).$equals(arg1);
                    return iA1;
            }
        }
    }
}
