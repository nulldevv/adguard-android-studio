package lowered.io.sentry;

/** SentryCrashLastRunState.java (io.sentry.y1) */
public final class SentryCrashLastRunState {
    /** Lio/sentry/y1; */
    public static Object d;
    public boolean a;
    /** Ljava/lang/Boolean; */
    public Object b;
    /** Ljava/lang/Object; */
    public Object c;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.io.sentry.SentryCrashLastRunState.$allocate();
        ((api.io.sentry.SentryCrashLastRunState) o0).$init();
        api.io.sentry.SentryCrashLastRunState.d = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        ((api.java.lang.Object) self).$init();
        o0 = api.java.lang.Object.$allocate();
        ((api.java.lang.Object) o0).$init();
        ((api.io.sentry.SentryCrashLastRunState) self).c = o0;
        return;
    }

    /** a()Lio/sentry/y1; */
    public static Object a() throws Throwable {
        Object o0 = null;
        o0 = api.io.sentry.SentryCrashLastRunState.d;
        return o0;
    }

    /** b(Z)V */
    public static void b(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        int i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.io.sentry.SentryCrashLastRunState) self).c;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        i1 = ((api.io.sentry.SentryCrashLastRunState) self).a;
                        if (i1 != 0) { block = 4; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    try {
                        oA1 = api.java.lang.Boolean.valueOf(arg1);
                        ((api.io.sentry.SentryCrashLastRunState) self).b = oA1;
                        arg1 = 1;
                        ((api.io.sentry.SentryCrashLastRunState) self).a = arg1;
                        block = 4; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 3:
                    try {
                        oA1 = caughtError;
                        block = 5; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 4:
                    try {
                        bridge.Runtime.unlock(o0);
                        return;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 5:
                    try {
                        bridge.Runtime.unlock(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 6:
                    throw (Throwable) oA1;
            }
        }
    }
}
