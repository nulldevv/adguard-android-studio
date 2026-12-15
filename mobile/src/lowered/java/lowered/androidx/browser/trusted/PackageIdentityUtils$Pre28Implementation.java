package lowered.androidx.browser.trusted;

/** PackageIdentityUtils.java (androidx.browser.trusted.PackageIdentityUtils$Pre28Implementation) */
public final class PackageIdentityUtils$Pre28Implementation {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** getFingerprintsForPackage(Ljava/lang/String;Landroid/content/pm/PackageManager;)Ljava/util/List; */
    public static Object getFingerprintsForPackage(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 64;
                    arg1 = ((api.android.content.pm.PackageManager) arg2).getPackageInfo(arg1, i0);
                    arg2 = api.java.util.ArrayList.$allocate();
                    o0 = ((api.android.content.pm.PackageInfo) arg1).signatures;
                    i0 = java.lang.reflect.Array.getLength(o0);
                    ((api.java.util.ArrayList) arg2).$init(i0);
                    arg1 = ((api.android.content.pm.PackageInfo) arg1).signatures;
                    i0 = java.lang.reflect.Array.getLength(arg1);
                    i1 = 0;
                    o1 = null;
                case 1:
                    if (i1 >= i0) { block = 5; continue; }
                case 2:
                    o2 = ((Object[]) arg1)[i1];
                    o2 = api.androidx.browser.trusted.PackageIdentityUtils.getCertificateSHA256Fingerprint(o2);
                    if (o2 != null) { block = 4; continue; }
                case 3:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
                case 4:
                    ((api.java.util.List) arg2).add(o2);
                    i1 = i1 + 1;
                    block = 1; continue;
                case 5:
                    return arg2;
            }
        }
    }

    /** packageMatchesToken(Ljava/lang/String;Landroid/content/pm/PackageManager;Landroidx/browser/trusted/TokenContents;)Z */
    public static int packageMatchesToken(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.browser.trusted.TokenContents) arg3).getPackageName();
                    i0 = ((api.java.lang.String) arg1).$equals(o0);
                    i1 = 0;
                    o1 = null;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    return i1;
                case 2:
                    arg2 = ((api.androidx.browser.trusted.PackageIdentityUtils$Pre28Implementation) self).getFingerprintsForPackage(arg1, arg2);
                    if (arg2 != null) { block = 4; continue; }
                case 3:
                    return i1;
                case 4:
                    arg1 = api.androidx.browser.trusted.TokenContents.create(arg1, arg2);
                    iA1 = ((api.androidx.browser.trusted.TokenContents) arg3).$equals(arg1);
                    return iA1;
            }
        }
    }
}
