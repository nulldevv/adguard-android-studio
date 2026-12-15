package lowered.t2;

/** WebViewAvailabilityChecker.kt (t2.d) */
public final class WebViewAvailabilityChecker {
    /** Lt2/d; */
    public static Object a;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.t2.WebViewAvailabilityChecker.$allocate();
        ((api.t2.WebViewAvailabilityChecker) o0).$init();
        api.t2.WebViewAvailabilityChecker.a = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** b(Lt2/d;LC3/n;Landroid/content/Context;ILjava/lang/Object;)Z */
    public static int b(Object arg1, Object arg2, Object arg3, int arg4, Object arg5) throws Throwable {
        int iA0 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg4 = arg4 & 2;
                    if (arg4 == 0) { block = 2; continue; }
                case 1:
                    iA2 = 0;
                    arg3 = null;
                case 2:
                    iA0 = ((api.t2.WebViewAvailabilityChecker) arg1).a(arg2, arg3);
                    return iA0;
            }
        }
    }

    /** a(LC3/n;Landroid/content/Context;)Z */
    public static int a(Object self, Object log, Object context) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "log";
                    api.kotlin.jvm.internal.Intrinsics.g(log, o0);
                case 1:
                    try {
                        api.android.webkit.WebStorage.getInstance();
                        if (context == null) { block = 5; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 2:
                    try {
                        o0 = api.android.webkit.WebView.$allocate();
                        ((api.android.webkit.WebView) o0).$init(context);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    block = 5; continue;
                case 4:
                    context = caughtError;
                    block = 6; continue;
                case 5:
                    iA1 = 0;
                    log = null;
                    block = 7; continue;
                case 6:
                    o0 = "WebView is not available. Possible reason: system WebView app is disabled or stopped";
                    ((api.C3.Logger) log).error(o0, context);
                    iA1 = 1;
                case 7:
                    return iA1;
            }
        }
    }
}
