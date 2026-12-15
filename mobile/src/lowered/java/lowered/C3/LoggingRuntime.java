package lowered.C3;

/** LoggingRuntime.kt (C3.s) */
public final class LoggingRuntime {
    /** LC3/s; */
    public static Object a;
    /** Ljava/lang/Object; */
    public static Object installLock;
    /** Lt7/a; */
    public static volatile Object c;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.C3.LoggingRuntime.$allocate();
        ((api.C3.LoggingRuntime) o0).$init();
        api.C3.LoggingRuntime.a = o0;
        o0 = api.java.lang.Object.$allocate();
        ((api.java.lang.Object) o0).$init();
        api.C3.LoggingRuntime.installLock = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** a()Lt7/a; */
    public static Object a(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.C3.LoggingRuntime.installed;
        return o0;
    }

    /** b(Lt7/a;)V */
    public static void b(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "source";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = api.C3.LoggingRuntime.installLock;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        o1 = api.C3.LoggingRuntime.installed;
                        if (o1 != null) { block = 5; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 2:
                    try {
                        api.C3.LoggingRuntime.installed = arg1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    bridge.Runtime.unlock(o0);
                    return;
                case 4:
                    arg1 = caughtError;
                    block = 9; continue;
                case 5:
                    if (o1 != arg1) { block = 8; continue; }
                case 6:
                    try {
                        arg1 = api.e7.Unit.a;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 7:
                    bridge.Runtime.unlock(o0);
                    return;
                case 8:
                    try {
                        arg1 = "A logging dispatcher source is already installed; the kit installs one source per process";
                        o1 = api.java.lang.IllegalStateException.$allocate();
                        arg1 = ((api.java.lang.Object) arg1).$toString();
                        ((api.java.lang.IllegalStateException) o1).$init(arg1);
                        throw (Throwable) o1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 9:
                    bridge.Runtime.unlock(o0);
                    throw (Throwable) arg1;
            }
        }
    }
}
