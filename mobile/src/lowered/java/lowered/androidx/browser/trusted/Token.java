package lowered.androidx.browser.trusted;

/** Token.java (androidx.browser.trusted.Token) */
public final class Token {
    public static final String TAG = "Token";
    /** Landroidx/browser/trusted/TokenContents; */
    public Object mContents;

    /** <init>(Landroidx/browser/trusted/TokenContents;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.java.lang.Object) self).$init();
        ((api.androidx.browser.trusted.Token) self).mContents = arg1;
        return;
    }

    /** create(Ljava/lang/String;Landroid/content/pm/PackageManager;)Landroidx/browser/trusted/Token; */
    public static Object create(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg2 = api.androidx.browser.trusted.PackageIdentityUtils.getFingerprintsForPackage(arg1, arg2);
                    i0 = 0;
                    o0 = null;
                    if (arg2 != null) { block = 2; continue; }
                case 1:
                    return o0;
                case 2:
                    try {
                        o1 = api.androidx.browser.trusted.Token.$allocate();
                        arg1 = api.androidx.browser.trusted.TokenContents.create(arg1, arg2);
                        ((api.androidx.browser.trusted.Token) o1).$init(arg1);
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    return o1;
                case 4:
                    arg1 = caughtError;
                    arg2 = "Token";
                    o1 = "Exception when creating token.";
                    api.io.sentry.android.core.SentryLogcatAdapter.e(arg2, o1, arg1);
                    return o0;
            }
        }
    }

    /** deserialize([B)Landroidx/browser/trusted/Token; */
    public static Object deserialize(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.androidx.browser.trusted.Token.$allocate();
        arg1 = api.androidx.browser.trusted.TokenContents.deserialize(arg1);
        ((api.androidx.browser.trusted.Token) o0).$init(arg1);
        return o0;
    }

    /** matches(Ljava/lang/String;Landroid/content/pm/PackageManager;)Z */
    public static int matches(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = ((api.androidx.browser.trusted.Token) self).mContents;
        iA1 = api.androidx.browser.trusted.PackageIdentityUtils.packageMatchesToken(arg1, arg2, o0);
        return iA1;
    }

    /** serialize()[B */
    public static Object serialize(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.browser.trusted.Token) self).mContents;
        o0 = ((api.androidx.browser.trusted.TokenContents) o0).serialize();
        return o0;
    }
}
