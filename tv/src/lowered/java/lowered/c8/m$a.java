package lowered.c8;

/** c8.m$a */
public final class m$a {
    /** Ljava/lang/Runnable; */
    public Object e;
    /** Lc8/m; */
    public Object i;

    /** <init>(Lc8/m;Ljava/lang/Runnable;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.c8.m$a) self).i = arg1;
        ((api.java.lang.Object) self).$init();
        ((api.c8.m$a) self).e = arg2;
        return;
    }

    /** run()V */
    public static void run(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                case 1:
                    try {
                        o1 = ((api.c8.m$a) self).e;
                        ((api.java.lang.Runnable) o1).run();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    block = 4; continue;
                case 3:
                    o1 = caughtError;
                    o2 = api.r6.h.e;
                    api.X7.F.a(o2, o1);
                case 4:
                    o1 = ((api.c8.m$a) self).i;
                    o1 = api.c8.m.A0(o1);
                    if (o1 != null) { block = 6; continue; }
                case 5:
                    return;
                case 6:
                    ((api.c8.m$a) self).e = o1;
                    i0 = i0 + 1;
                    i1 = 16;
                    if (i0 < i1) { block = 1; continue; }
                case 7:
                    o1 = ((api.c8.m$a) self).i;
                    o1 = api.c8.m.N(o1);
                    o2 = ((api.c8.m$a) self).i;
                    i1 = ((api.X7.D) o1).isDispatchNeeded(o2);
                    if (i1 == 0) { block = 1; continue; }
                case 8:
                    o0 = ((api.c8.m$a) self).i;
                    o0 = api.c8.m.N(o0);
                    o1 = ((api.c8.m$a) self).i;
                    ((api.X7.D) o0).dispatch(o1, self);
                    return;
            }
        }
    }
}
