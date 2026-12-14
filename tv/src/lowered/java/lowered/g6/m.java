package lowered.g6;

/** g6.m */
public final class m {
    /** Lg6/m; */
    public static Object c;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.g6.m.$allocate();
        ((api.g6.m) o0).$init();
        api.g6.m.c = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.X5.g) self).$init();
        return;
    }

    /** e()Lg6/m; */
    public static Object e() throws Throwable {
        Object o0 = null;
        o0 = api.g6.m.c;
        return o0;
    }

    /** c()LX5/g$b; */
    public static Object c(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.g6.m$c.$allocate();
        ((api.g6.m$c) o0).$init();
        return o0;
    }

    /** d(Ljava/lang/Runnable;JLjava/util/concurrent/TimeUnit;)LY5/b; */
    public static Object d(Object self, Object arg1, long arg2, Object arg3) throws Throwable {
        Object oA2 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        ((api.java.util.concurrent.TimeUnit) arg3).sleep(arg2);
                        arg1 = api.j6.a.l(arg1);
                        ((api.java.lang.Runnable) arg1).run();
                    } catch (caught.api.java.lang.InterruptedException error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    block = 3; continue;
                case 2:
                    arg1 = caughtError;
                    oA2 = api.java.lang.Thread.currentThread();
                    ((api.java.lang.Thread) oA2).interrupt();
                    api.j6.a.k(arg1);
                case 3:
                    arg1 = api.b6.b.INSTANCE;
                    return arg1;
            }
        }
    }
}
