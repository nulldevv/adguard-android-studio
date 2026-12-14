package lowered.m3;

/** m3.t$b */
public final class t$b {
    /** Ljava/lang/Runnable; */
    public Object a;
    public boolean b;
    /** Lm3/t; */
    public Object c;

    /** <init>(Lm3/t;Ljava/lang/Runnable;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "command";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        ((api.m3.t$b) self).c = arg1;
        ((api.java.lang.Object) self).$init();
        ((api.m3.t$b) self).a = arg2;
        return;
    }

    /** a()Ljava/lang/Runnable; */
    public static Object a(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.m3.t$b) self).a;
        return o0;
    }

    /** b()Z */
    public static int b(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.m3.t$b) self).b;
        return i0;
    }

    /** c()V */
    public static void c(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.m3.t$b) self).c;
                    o0 = api.m3.t.i(o0, self);
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    try {
                        ((api.java.lang.Runnable) o0).run();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 3:
                    o1 = ((api.m3.t$b) self).c;
                    api.m3.t.f(o1);
                    i1 = (o0 instanceof api.m3.t$a ? 1 : 0);
                    if (i1 == 0) { block = 5; continue; }
                case 4:
                    o0 = bridge.Runtime.cast(o0, api.m3.t$a.class);
                    block = 6; continue;
                case 5:
                    i0 = 0;
                    o0 = null;
                case 6:
                    if (o0 == null) { block = 10; continue; }
                case 7:
                    o0 = ((api.m3.t$a) o0).a();
                    if (o0 != null) { block = 9; continue; }
                case 8:
                    block = 10; continue;
                case 9:
                    throw (Throwable) o0;
                case 10:
                    return;
                case 11:
                    o0 = caughtError;
                    o1 = ((api.m3.t$b) self).c;
                    api.m3.t.f(o1);
                    throw (Throwable) o0;
            }
        }
    }

    /** d(Ljava/lang/Runnable;)V */
    public static void d(Object self, Object arg1) throws Throwable {
        ((api.m3.t$b) self).a = arg1;
        return;
    }

    /** e(Z)V */
    public static void e(Object self, int arg1) throws Throwable {
        ((api.m3.t$b) self).b = arg1;
        return;
    }
}
