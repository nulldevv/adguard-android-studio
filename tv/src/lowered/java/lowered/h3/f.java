package lowered.h3;

/** h3.f */
public final class f {
    /** Lp2/a; */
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
        o0 = api.p2.a.$allocate();
        i1 = 1;
        ((api.p2.a) o0).$init(i1);
        ((api.h3.f) self).a = o0;
        o0 = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) o0).$init();
        ((api.h3.f) self).b = o0;
        o0 = api.java.lang.Object.$allocate();
        ((api.java.lang.Object) o0).$init();
        ((api.h3.f) self).c = o0;
        return;
    }

    /** a(LB6/a;)V */
    public static void a(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "listener";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    o0 = ((api.h3.f) self).c;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        o1 = ((api.h3.f) self).b;
                        ((api.java.util.List) o1).add(arg1);
                        arg1 = api.m6.E.a;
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

    /** b()Lp2/a; */
    public static Object b(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.h3.f) self).a;
        return o0;
    }
}
