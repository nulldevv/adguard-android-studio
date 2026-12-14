package lowered.O6;

/** O6.c$b */
public final class c$b {
    /** Landroid/os/Handler; */
    public Object e;
    /** Ljava/lang/Runnable; */
    public Object i;
    public volatile boolean j;

    /** <init>(Landroid/os/Handler;Ljava/lang/Runnable;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.java.lang.Object) self).$init();
        ((api.O6.c$b) self).e = arg1;
        ((api.O6.c$b) self).i = arg2;
        return;
    }

    /** dispose()V */
    public static void dispose(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.O6.c$b) self).e;
        ((api.android.os.Handler) o0).removeCallbacks(self);
        i0 = 1;
        ((api.O6.c$b) self).j = i0;
        return;
    }

    /** run()V */
    public static void run(Object self) throws Throwable {
        Object o0 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = ((api.O6.c$b) self).i;
                        ((api.java.lang.Runnable) o0).run();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    block = 3; continue;
                case 2:
                    o0 = caughtError;
                    api.b7.a.k(o0);
                case 3:
                    return;
            }
        }
    }
}
