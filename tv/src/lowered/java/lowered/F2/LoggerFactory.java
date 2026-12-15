package lowered.F2;

/** LoggerFactory.kt (F2.q) */
public final class LoggerFactory {
    /** LF2/q; */
    public static Object a;
    /** Ljava/util/HashMap; */
    public static Object loggers;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.F2.LoggerFactory.$allocate();
        ((api.F2.LoggerFactory) o0).$init();
        api.F2.LoggerFactory.a = o0;
        o0 = api.java.util.HashMap.$allocate();
        ((api.java.util.HashMap) o0).$init();
        api.F2.LoggerFactory.loggers = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** a(Ljava/lang/String;)LF2/n; */
    public static Object a(Object self, Object label) throws Throwable {
        Object o0 = null, o1 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "label";
                    api.kotlin.jvm.internal.Intrinsics.f(label, o0);
                    bridge.Runtime.lock(self);
                case 1:
                    try {
                        o0 = api.F2.LoggerFactory.loggers;
                        o1 = ((api.java.util.Map) o0).get(label);
                        if (o1 != null) { block = 4; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    try {
                        o1 = api.F2.DefaultLogger.$allocate();
                        ((api.F2.DefaultLogger) o1).$init(label);
                        ((api.java.util.Map) o0).put(label, o1);
                        block = 4; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 3:
                    try {
                        label = caughtError;
                        block = 6; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 4:
                    try {
                        o1 = bridge.Runtime.cast(o1, api.F2.Logger.class);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 5:
                    bridge.Runtime.unlock(self);
                    return o1;
                case 6:
                    bridge.Runtime.unlock(self);
                    throw (Throwable) label;
            }
        }
    }

    /** b(Lkotlin/reflect/KClass;)LF2/n; */
    public static Object b(Object self, Object clazz) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "clazz";
                    api.kotlin.jvm.internal.Intrinsics.f(clazz, o0);
                    clazz = ((api.kotlin.reflect.KClass) clazz).getSimpleName();
                    if (clazz != null) { block = 2; continue; }
                case 1:
                    clazz = "UNKNOWN";
                case 2:
                    clazz = ((api.F2.LoggerFactory) self).a(clazz);
                    return clazz;
            }
        }
    }
}
