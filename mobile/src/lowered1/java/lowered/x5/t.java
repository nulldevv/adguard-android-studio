package lowered.x5;

/** x5.t */
public final class t {
    /** Ljava/util/List; */
    public Object a;
    public boolean b;
    /** Ljava/lang/Object; */
    public Object c;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        ((api.java.lang.Object) self).$init();
        o0 = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) o0).$init();
        ((api.x5.t) self).a = o0;
        o0 = api.java.lang.Object.$allocate();
        ((api.java.lang.Object) o0).$init();
        ((api.x5.t) self).c = o0;
        return;
    }

    /** a(Lx5/t;)V */
    public static void a(Object arg1) throws Throwable {
        ((api.x5.t) arg1).b();
        return;
    }

    /** b()V */
    public static void b(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.x5.t) self).c;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        o1 = ((api.x5.t) self).a;
                        o1 = api.f7.q.K(o1);
                        o1 = bridge.Runtime.cast(o1, api.kotlin.jvm.functions.Function1.class);
                        if (o1 != null) { block = 5; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 2:
                    try {
                        i1 = 0;
                        o1 = null;
                        ((api.x5.t) self).b = i1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    i1 = 0;
                    o1 = null;
                    block = 5; continue;
                case 4:
                    o1 = caughtError;
                    block = 8; continue;
                case 5:
                    bridge.Runtime.unlock(o0);
                    if (o1 == null) { block = 7; continue; }
                case 6:
                    o0 = api.x5.t$a.$allocate();
                    ((api.x5.t$a) o0).$init(self);
                    ((api.kotlin.jvm.functions.Function1) o1).invoke(o0);
                case 7:
                    return;
                case 8:
                    bridge.Runtime.unlock(o0);
                    throw (Throwable) o1;
            }
        }
    }

    /** c(Lkotlin/jvm/functions/Function1;)V */
    public static void c(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "element";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = ((api.x5.t) self).c;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        o1 = ((api.x5.t) self).a;
                        ((api.java.util.List) o1).add(arg1);
                        iA1 = ((api.x5.t) self).b;
                        if (iA1 == 0) { block = 3; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 2:
                    try {
                        iA1 = 0;
                        arg1 = null;
                        block = 4; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 3:
                    try {
                        iA1 = 1;
                        ((api.x5.t) self).b = iA1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 4:
                    bridge.Runtime.unlock(o0);
                    if (iA1 == 0) { block = 6; continue; }
                case 5:
                    ((api.x5.t) self).b();
                case 6:
                    return;
                case 7:
                    arg1 = caughtError;
                    bridge.Runtime.unlock(o0);
                    throw (Throwable) arg1;
            }
        }
    }

    /** d()V */
    public static void d(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.x5.t) self).c;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        o1 = ((api.x5.t) self).a;
                        ((api.java.util.List) o1).clear();
                        o1 = api.e7.E.a;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    bridge.Runtime.unlock(o0);
                    return;
                case 3:
                    o1 = caughtError;
                    bridge.Runtime.unlock(o0);
                    throw (Throwable) o1;
            }
        }
    }
}
