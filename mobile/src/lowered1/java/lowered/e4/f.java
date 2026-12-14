package lowered.e4;

/** e4.f */
public final class f {
    /** Lm3/a; */
    public Object a;
    /** Ljava/util/List; */
    public Object b;
    /** Ljava/lang/Object; */
    public Object c;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        ((api.java.lang.Object) self).$init();
        o0 = api.m3.a.$allocate();
        i1 = 1;
        ((api.m3.a) o0).$init(i1);
        ((api.e4.f) self).a = o0;
        o0 = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) o0).$init();
        ((api.e4.f) self).b = o0;
        o0 = api.java.lang.Object.$allocate();
        ((api.java.lang.Object) o0).$init();
        ((api.e4.f) self).c = o0;
        return;
    }

    /** a(Lt7/a;)V */
    public static void a(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "listener";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = ((api.e4.f) self).c;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        o1 = ((api.e4.f) self).b;
                        ((api.java.util.List) o1).add(arg1);
                        arg1 = api.e7.E.a;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    bridge.Runtime.unlock(o0);
                    return;
                case 3:
                    arg1 = caughtError;
                    bridge.Runtime.unlock(o0);
                    throw (Throwable) arg1;
            }
        }
    }

    /** b()Ljava/util/List; */
    public static Object b(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.e4.f) self).c;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        o1 = ((api.e4.f) self).b;
                        o1 = api.f7.q.Z0(o1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    bridge.Runtime.unlock(o0);
                    return o1;
                case 3:
                    o1 = caughtError;
                    bridge.Runtime.unlock(o0);
                    throw (Throwable) o1;
            }
        }
    }

    /** c()Lm3/a; */
    public static Object c(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.e4.f) self).a;
        return o0;
    }
}
