package lowered.E;

/** E.d */
public final class d {
    /** Lp1/c; */
    public Object a;
    /** Ljava/lang/Object; */
    public Object b;

    /** <init>(Lp1/c;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "storage";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        ((api.java.lang.Object) self).$init();
        ((api.E.d) self).a = arg1;
        arg1 = api.java.lang.Object.$allocate();
        ((api.java.lang.Object) arg1).$init();
        ((api.E.d) self).b = arg1;
        return;
    }

    /** a(Lkotlin/jvm/functions/Function1;)V */
    public static void a(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "transform";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    o0 = ((api.E.d) self).b;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        o1 = ((api.E.d) self).a;
                        o1 = ((api.p1.c) o1).f();
                        arg1 = ((api.kotlin.jvm.functions.Function1) arg1).invoke(o1);
                        arg1 = bridge.Runtime.cast(arg1, api.java.util.Set.class);
                        i1 = api.kotlin.jvm.internal.p.a(arg1, o1);
                        if (i1 != 0) { block = 4; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    try {
                        o1 = ((api.E.d) self).a;
                        ((api.p1.c) o1).c(arg1);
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
                        arg1 = api.m6.E.a;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 5:
                    bridge.Runtime.unlock(o0);
                    return;
                case 6:
                    bridge.Runtime.unlock(o0);
                    throw (Throwable) arg1;
            }
        }
    }

    /** b()Ljava/util/Set; */
    public static Object b(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.E.d) self).b;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        o1 = ((api.E.d) self).a;
                        o1 = ((api.p1.c) o1).f();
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
}
