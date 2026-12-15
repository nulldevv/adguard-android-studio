package lowered.androidx.browser.trusted;

/** PackageIdentityUtils.java (androidx.browser.trusted.PackageIdentityUtils) */
public final class PackageIdentityUtils {
    public static final String TAG = "PackageIdentity";

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** getCertificateSHA256Fingerprint(Landroid/content/pm/Signature;)[B */
    public static Object getCertificateSHA256Fingerprint(Object arg1) throws Throwable {
        Object o0 = null;
        int iA0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = "SHA256";
                        o0 = api.java.security.MessageDigest.getInstance(o0);
                        arg1 = ((api.android.content.pm.Signature) arg1).toByteArray();
                        arg1 = ((api.java.security.MessageDigest) o0).digest(arg1);
                    } catch (caught.api.java.security.NoSuchAlgorithmException error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    return arg1;
                case 2:
                    iA0 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }

    /** getFingerprintsForPackage(Ljava/lang/String;Landroid/content/pm/PackageManager;)Ljava/util/List; */
    public static Object getFingerprintsForPackage(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int iA0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = api.androidx.browser.trusted.PackageIdentityUtils.getImpl();
                        arg1 = ((api.androidx.browser.trusted.PackageIdentityUtils$SignaturesCompat) o0).getFingerprintsForPackage(arg1, arg2);
                    } catch (caught.api.android.content.pm.PackageManager$NameNotFoundException error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    return arg1;
                case 2:
                    arg1 = caughtError;
                    arg2 = "PackageIdentity";
                    o0 = "Could not get fingerprint for package.";
                    api.io.sentry.android.core.SentryLogcatAdapter.e(arg2, o0, arg1);
                    iA0 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }

    /** getImpl()Landroidx/browser/trusted/PackageIdentityUtils$SignaturesCompat; */
    public static Object getImpl() throws Throwable {
        Object o0 = null;
        o0 = api.androidx.browser.trusted.PackageIdentityUtils$Api28Implementation.$allocate();
        ((api.androidx.browser.trusted.PackageIdentityUtils$Api28Implementation) o0).$init();
        return o0;
    }

    /** packageMatchesToken(Ljava/lang/String;Landroid/content/pm/PackageManager;Landroidx/browser/trusted/TokenContents;)Z */
    public static int packageMatchesToken(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int iA0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = api.androidx.browser.trusted.PackageIdentityUtils.getImpl();
                        iA0 = ((api.androidx.browser.trusted.PackageIdentityUtils$SignaturesCompat) o0).packageMatchesToken(arg1, arg2, arg3);
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 3; continue;
                    } catch (caught.api.android.content.pm.PackageManager$NameNotFoundException error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    return iA0;
                case 2:
                    arg1 = caughtError;
                    block = 4; continue;
                case 3:
                    arg1 = caughtError;
                case 4:
                    arg2 = "PackageIdentity";
                    arg3 = "Could not check if package matches token.";
                    api.io.sentry.android.core.SentryLogcatAdapter.e(arg2, arg3, arg1);
                    iA0 = 0;
                    arg1 = null;
                    return iA0;
            }
        }
    }
}
