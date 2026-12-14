package lowered.Y6;

/** Y6.d$c$a */
public final class d$c$a {
    /** Ljava/lang/Runnable; */
    public Object e;

    /** <init>(Ljava/lang/Runnable;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.java.util.concurrent.atomic.AtomicBoolean) self).$init();
        ((api.Y6.d$c$a) self).e = arg1;
        return;
    }

    /** dispose()V */
    public static void dispose(Object self) throws Throwable {
        int i0 = 0;
        i0 = 1;
        ((api.java.util.concurrent.atomic.AtomicBoolean) self).lazySet(i0);
        return;
    }

    /** run()V */
    public static void run(Object self) throws Throwable {
        Object o1 = null;
        int i0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.util.concurrent.atomic.AtomicBoolean) self).get();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    i0 = 1;
                case 3:
                    try {
                        o1 = ((api.Y6.d$c$a) self).e;
                        ((api.java.lang.Runnable) o1).run();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 4:
                    ((api.java.util.concurrent.atomic.AtomicBoolean) self).lazySet(i0);
                    return;
                case 5:
                    o1 = caughtError;
                case 6:
                    try {
                        api.b7.a.k(o1);
                        throw (Throwable) o1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 7:
                    o1 = caughtError;
                    ((api.java.util.concurrent.atomic.AtomicBoolean) self).lazySet(i0);
                    throw (Throwable) o1;
            }
        }
    }
}
