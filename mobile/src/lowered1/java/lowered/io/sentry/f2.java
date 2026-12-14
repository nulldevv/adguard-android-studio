package lowered.io.sentry;

/** io.sentry.f2 */
public final class f2 {
    /** Lio/sentry/f2; */
    public static volatile Object c;
    /** Ljava/util/Set; */
    public Object a;
    /** Ljava/util/Set; */
    public Object b;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        ((api.java.lang.Object) self).$init();
        o0 = api.java.util.concurrent.CopyOnWriteArraySet.$allocate();
        ((api.java.util.concurrent.CopyOnWriteArraySet) o0).$init();
        ((api.io.sentry.f2) self).a = o0;
        o0 = api.java.util.concurrent.CopyOnWriteArraySet.$allocate();
        ((api.java.util.concurrent.CopyOnWriteArraySet) o0).$init();
        ((api.io.sentry.f2) self).b = o0;
        return;
    }

    /** c()Lio/sentry/f2; */
    public static Object c() throws Throwable {
        Object o0 = null, o1 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.io.sentry.f2.c;
                    if (o0 != null) { block = 8; continue; }
                case 1:
                    o0 = api.io.sentry.f2.class;
                    bridge.Runtime.lock(o0);
                case 2:
                    try {
                        o1 = api.io.sentry.f2.c;
                        if (o1 != null) { block = 5; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    try {
                        o1 = api.io.sentry.f2.$allocate();
                        ((api.io.sentry.f2) o1).$init();
                        api.io.sentry.f2.c = o1;
                        block = 5; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 4:
                    try {
                        o1 = caughtError;
                        block = 6; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 5:
                    try {
                        bridge.Runtime.unlock(o0);
                        block = 8; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 6:
                    try {
                        bridge.Runtime.unlock(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 7:
                    throw (Throwable) o1;
                case 8:
                    o0 = api.io.sentry.f2.c;
                    return o0;
            }
        }
    }

    /** a(Ljava/lang/String;)V */
    public static void a(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "integration is required.";
        api.io.sentry.util.p.c(arg1, o0);
        o0 = ((api.io.sentry.f2) self).a;
        ((api.java.util.Set) o0).add(arg1);
        return;
    }

    /** b(Ljava/lang/String;Ljava/lang/String;)V */
    public static void b(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "name is required.";
        api.io.sentry.util.p.c(arg1, o0);
        o0 = "version is required.";
        api.io.sentry.util.p.c(arg2, o0);
        o0 = api.io.sentry.protocol.s.$allocate();
        ((api.io.sentry.protocol.s) o0).$init(arg1, arg2);
        arg1 = ((api.io.sentry.f2) self).b;
        ((api.java.util.Set) arg1).add(o0);
        return;
    }

    /** d()Ljava/util/Set; */
    public static Object d(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.f2) self).a;
        return o0;
    }

    /** e()Ljava/util/Set; */
    public static Object e(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.f2) self).b;
        return o0;
    }
}
