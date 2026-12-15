package lowered.C3;

/** LoggerFactory.kt (C3.q) */
public final class LoggerFactory {
    /** LC3/q; */
    public static Object a;
    /** Ljava/util/HashMap; */
    public static Object loggers;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.C3.LoggerFactory.$allocate();
        ((api.C3.LoggerFactory) o0).$init();
        api.C3.LoggerFactory.a = o0;
        o0 = api.java.util.HashMap.$allocate();
        ((api.java.util.HashMap) o0).$init();
        api.C3.LoggerFactory.loggers = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** a(Ljava/lang/String;)LC3/n; */
    public static Object a(Object self, Object label) throws Throwable {
        Object o0 = null, o1 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "label";
                    api.kotlin.jvm.internal.Intrinsics.g(label, o0);
                    bridge.Runtime.lock(self);
                case 1:
                    try {
                        o0 = api.C3.LoggerFactory.loggers;
                        o1 = ((api.java.util.Map) o0).get(label);
                        if (o1 != null) { block = 4; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    try {
                        o1 = api.C3.DefaultLogger.$allocate();
                        ((api.C3.DefaultLogger) o1).$init(label);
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
                        o1 = bridge.Runtime.cast(o1, api.C3.Logger.class);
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

    /** b(Lkotlin/reflect/KClass;)LC3/n; */
    public static Object b(Object self, Object clazz) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "clazz";
                    api.kotlin.jvm.internal.Intrinsics.g(clazz, o0);
                    clazz = ((api.kotlin.reflect.KClass) clazz).getSimpleName();
                    if (clazz != null) { block = 2; continue; }
                case 1:
                    clazz = "UNKNOWN";
                case 2:
                    clazz = ((api.C3.LoggerFactory) self).a(clazz);
                    return clazz;
            }
        }
    }
}
