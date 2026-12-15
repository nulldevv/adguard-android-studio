package lowered.io.sentry.android.core;

/** LoadClass.java (io.sentry.android.core.h0) */
public final class LoadClass {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** a(Ljava/lang/String;Lio/sentry/ILogger;)Z */
    public static int a(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.io.sentry.android.core.LoadClass) self).c(arg1, arg2);
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    iA1 = 1;
                    block = 3; continue;
                case 2:
                    iA1 = 0;
                    arg1 = null;
                case 3:
                    return iA1;
            }
        }
    }

    /** b(Ljava/lang/String;Lio/sentry/q2;)Z */
    public static int b(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg2 == null) { block = 2; continue; }
                case 1:
                    arg2 = ((api.io.sentry.SentryOptions) arg2).getLogger();
                    block = 3; continue;
                case 2:
                    iA2 = 0;
                    arg2 = null;
                case 3:
                    iA1 = ((api.io.sentry.android.core.LoadClass) self).a(arg1, arg2);
                    return iA1;
            }
        }
    }

    /** c(Ljava/lang/String;Lio/sentry/ILogger;)Ljava/lang/Class; */
    public static Object c(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        arg1 = api.java.lang.Class.forName(arg1);
                    } catch (caught.api.java.lang.ClassNotFoundException error) {
                        caughtError = error;
                        block = 6; continue;
                    } catch (caught.api.java.lang.UnsatisfiedLinkError error) {
                        caughtError = error;
                        block = 4; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    return arg1;
                case 2:
                    o0 = caughtError;
                    if (arg2 == null) { block = 8; continue; }
                case 3:
                    o1 = api.io.sentry.SentryLevel.ERROR;
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "Failed to initialize ";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    ((api.java.lang.StringBuilder) o2).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.io.sentry.ILogger) arg2).b(o1, arg1, o0);
                    block = 8; continue;
                case 4:
                    o0 = caughtError;
                    if (arg2 == null) { block = 8; continue; }
                case 5:
                    o1 = api.io.sentry.SentryLevel.ERROR;
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "Failed to load (UnsatisfiedLinkError) ";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    ((api.java.lang.StringBuilder) o2).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.io.sentry.ILogger) arg2).b(o1, arg1, o0);
                    block = 8; continue;
                case 6:
                    o0 = caughtError;
                    if (arg2 == null) { block = 8; continue; }
                case 7:
                    o1 = api.io.sentry.SentryLevel.DEBUG;
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "Class not available:";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    ((api.java.lang.StringBuilder) o2).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.io.sentry.ILogger) arg2).b(o1, arg1, o0);
                case 8:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }
}
