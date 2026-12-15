package lowered.p2;

/** JavaExecutorServiceView.kt (p2.s$b) */
public final class JavaExecutorServiceView$b {
    /** Ljava/lang/Runnable; */
    public Object command;
    public boolean started;
    /** Lp2/s; */
    public Object c;

    /** <init>(Lp2/s;Ljava/lang/Runnable;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "command";
        api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
        ((api.p2.JavaExecutorServiceView$b) self).c = arg1;
        ((api.java.lang.Object) self).$init();
        ((api.p2.JavaExecutorServiceView$b) self).command = arg2;
        return;
    }

    /** a()Ljava/lang/Runnable; */
    public static Object getCommand(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.p2.JavaExecutorServiceView$b) self).command;
        return o0;
    }

    /** b()Z */
    public static int getStarted(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.p2.JavaExecutorServiceView$b) self).started;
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
                    o0 = ((api.p2.JavaExecutorServiceView$b) self).c;
                    o0 = api.p2.JavaExecutorServiceView$s.i(o0, self);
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
                    o1 = ((api.p2.JavaExecutorServiceView$b) self).c;
                    api.p2.JavaExecutorServiceView$s.f(o1);
                    i1 = (o0 instanceof api.p2.JavaExecutorServiceView$a ? 1 : 0);
                    if (i1 == 0) { block = 5; continue; }
                case 4:
                    o0 = bridge.Runtime.cast(o0, api.p2.JavaExecutorServiceView$a.class);
                    block = 6; continue;
                case 5:
                    i0 = 0;
                    o0 = null;
                case 6:
                    if (o0 == null) { block = 10; continue; }
                case 7:
                    o0 = ((api.p2.JavaExecutorServiceView$a) o0).a();
                    if (o0 != null) { block = 9; continue; }
                case 8:
                    block = 10; continue;
                case 9:
                    throw (Throwable) o0;
                case 10:
                    return;
                case 11:
                    o0 = caughtError;
                    o1 = ((api.p2.JavaExecutorServiceView$b) self).c;
                    api.p2.JavaExecutorServiceView$s.f(o1);
                    throw (Throwable) o0;
            }
        }
    }

    /** d(Ljava/lang/Runnable;)V */
    public static void setCommand(Object self, Object arg1) throws Throwable {
        ((api.p2.JavaExecutorServiceView$b) self).command = arg1;
        return;
    }

    /** e(Z)V */
    public static void setStarted(Object self, int arg1) throws Throwable {
        ((api.p2.JavaExecutorServiceView$b) self).started = arg1;
        return;
    }
}
