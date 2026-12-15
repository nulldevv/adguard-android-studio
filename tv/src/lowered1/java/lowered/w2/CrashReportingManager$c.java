package lowered.w2;

/** CrashReportingManager.kt (w2.b$c) */
public final class CrashReportingManager$c {
    /** Lw2/b; */
    public Object e;

    /** <init>(Lw2/b;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        ((api.w2.CrashReportingManager$c) self).e = arg1;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        ((api.w2.CrashReportingManager$c) self).invoke();
        o0 = api.m6.Unit.a;
        return o0;
    }

    /** invoke()V */
    public static void invoke$2(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.w2.CrashReportingManager$c) self).e;
                    o0 = api.w2.CrashReportingManager.g(o0);
                    i0 = ((api.w2.CrashReportingManagerStorage) o0).i();
                    o1 = ((api.w2.CrashReportingManager$c) self).e;
                    o1 = ((api.w2.CrashReportingManager) o1).get_sentryApi();
                    i1 = ((api.w2.SentryApi) o1).isEnabled();
                    if (i0 != i1) { block = 5; continue; }
                case 1:
                    o1 = api.w2.CrashReportingManager.f();
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    o0 = "enabled";
                    block = 4; continue;
                case 3:
                    o0 = "disabled";
                case 4:
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "Sentry is already ";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    ((api.java.lang.StringBuilder) o2).append(o0);
                    o0 = ". Do nothing";
                    ((api.java.lang.StringBuilder) o2).append(o0);
                    o0 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.F2.Logger) o1).debug(o0);
                    block = 14; continue;
                case 5:
                    if (i0 == 0) { block = 10; continue; }
                case 6:
                    o0 = api.w2.CrashReportingManager.f();
                    o1 = ((api.w2.CrashReportingManager$c) self).e;
                case 7:
                    try {
                        api.w2.CrashReportingManager.h(o1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 8:
                    block = 14; continue;
                case 9:
                    o1 = caughtError;
                    o2 = "Sentry can\'t be initialized";
                    ((api.F2.Logger) o0).error(o2, o1);
                    block = 14; continue;
                case 10:
                    o0 = api.w2.CrashReportingManager.f();
                    o1 = ((api.w2.CrashReportingManager$c) self).e;
                case 11:
                    try {
                        api.w2.CrashReportingManager.d(o1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 13; continue;
                    }
                case 12:
                    block = 14; continue;
                case 13:
                    o1 = caughtError;
                    o2 = "Sentry can\'t be closed";
                    ((api.F2.Logger) o0).error(o2, o1);
                case 14:
                    return;
            }
        }
    }
}
