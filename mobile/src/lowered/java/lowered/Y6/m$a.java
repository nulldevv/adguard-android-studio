package lowered.Y6;

/** Y6.m$a */
public final class m$a {
    /** Ljava/lang/Runnable; */
    public Object e;
    /** LY6/m$c; */
    public Object i;
    public long j;

    /** <init>(Ljava/lang/Runnable;LY6/m$c;J)V */
    public static void initialize(Object self, Object arg1, Object arg2, long arg3) throws Throwable {
        ((api.java.lang.Object) self).$init();
        ((api.Y6.m$a) self).e = arg1;
        ((api.Y6.m$a) self).i = arg2;
        ((api.Y6.m$a) self).j = arg3;
        return;
    }

    /** run()V */
    public static void run(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i4 = 0;
        long l0 = 0L, l2 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.Y6.m$a) self).i;
                    i0 = ((api.Y6.m$c) o0).k;
                    if (i0 != 0) { block = 8; continue; }
                case 1:
                    o0 = ((api.Y6.m$a) self).i;
                    o1 = api.java.util.concurrent.TimeUnit.MILLISECONDS;
                    l0 = ((api.P6.g$b) o0).a(o1);
                    l2 = ((api.Y6.m$a) self).j;
                    i4 = Long.compare(l2, l0);
                    if (i4 <= 0) { block = 6; continue; }
                case 2:
                    l2 = l2 - l0;
                case 3:
                    try {
                        api.java.lang.Thread.sleep(l2);
                    } catch (caught.api.java.lang.InterruptedException error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 4:
                    block = 6; continue;
                case 5:
                    o0 = caughtError;
                    o1 = api.java.lang.Thread.currentThread();
                    ((api.java.lang.Thread) o1).interrupt();
                    api.b7.a.k(o0);
                    return;
                case 6:
                    o0 = ((api.Y6.m$a) self).i;
                    i0 = ((api.Y6.m$c) o0).k;
                    if (i0 != 0) { block = 8; continue; }
                case 7:
                    o0 = ((api.Y6.m$a) self).e;
                    ((api.java.lang.Runnable) o0).run();
                case 8:
                    return;
            }
        }
    }
}
