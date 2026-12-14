package lowered.io.sentry.android.core;

/** io.sentry.android.core.S */
public final class S {
    /** Lio/sentry/android/core/S; */
    public static Object b;
    /** Ljava/lang/Boolean; */
    public Object a;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.io.sentry.android.core.S.$allocate();
        ((api.io.sentry.android.core.S) o0).$init();
        api.io.sentry.android.core.S.b = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        ((api.java.lang.Object) self).$init();
        i0 = 0;
        o0 = null;
        ((api.io.sentry.android.core.S) self).a = o0;
        return;
    }

    /** a()Lio/sentry/android/core/S; */
    public static Object a() throws Throwable {
        Object o0 = null;
        o0 = api.io.sentry.android.core.S.b;
        return o0;
    }

    /** b()Ljava/lang/Boolean; */
    public static Object b(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.android.core.S) self).a;
        return o0;
    }

    /** c(Z)V */
    public static void c(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    bridge.Runtime.lock(self);
                case 1:
                    try {
                        oA1 = api.java.lang.Boolean.valueOf(arg1);
                        ((api.io.sentry.android.core.S) self).a = oA1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    bridge.Runtime.unlock(self);
                    return;
                case 3:
                    oA1 = caughtError;
                    bridge.Runtime.unlock(self);
                    throw (Throwable) oA1;
            }
        }
    }
}
