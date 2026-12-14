package lowered.F2;

/** F2.q */
public final class q {
    /** LF2/q; */
    public static Object a;
    /** Ljava/util/HashMap; */
    public static Object b;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.F2.q.$allocate();
        ((api.F2.q) o0).$init();
        api.F2.q.a = o0;
        o0 = api.java.util.HashMap.$allocate();
        ((api.java.util.HashMap) o0).$init();
        api.F2.q.b = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** a(Ljava/lang/String;)LF2/n; */
    public static Object a(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "label";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    bridge.Runtime.lock(self);
                case 1:
                    try {
                        o0 = api.F2.q.b;
                        o1 = ((api.java.util.Map) o0).get(arg1);
                        if (o1 != null) { block = 4; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    try {
                        o1 = api.F2.b.$allocate();
                        ((api.F2.b) o1).$init(arg1);
                        ((api.java.util.Map) o0).put(arg1, o1);
                        block = 4; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 3:
                    try {
                        arg1 = caughtError;
                        block = 6; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 4:
                    try {
                        o1 = bridge.Runtime.cast(o1, api.F2.n.class);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 5:
                    bridge.Runtime.unlock(self);
                    return o1;
                case 6:
                    bridge.Runtime.unlock(self);
                    throw (Throwable) arg1;
            }
        }
    }

    /** b(Lkotlin/reflect/KClass;)LF2/n; */
    public static Object b(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "clazz";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    arg1 = ((api.kotlin.reflect.KClass) arg1).o();
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    arg1 = "UNKNOWN";
                case 2:
                    arg1 = ((api.F2.q) self).a(arg1);
                    return arg1;
            }
        }
    }
}
