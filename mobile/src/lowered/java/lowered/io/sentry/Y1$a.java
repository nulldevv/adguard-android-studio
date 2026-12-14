package lowered.io.sentry;

/** io.sentry.Y1$a */
public final class Y1$a {
    /** [B */
    public byte[] a;
    /** Ljava/util/concurrent/Callable; */
    public Object b;

    /** <init>(Ljava/util/concurrent/Callable;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.java.lang.Object) self).$init();
        ((api.io.sentry.Y1$a) self).b = arg1;
        return;
    }

    /** b([B)[B */
    public static Object b(Object arg1) throws Throwable {
        int iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    iA0 = 0;
                    arg1 = null;
                    arg1 = new byte[iA0];
                case 3:
                    return arg1;
            }
        }
    }

    /** a()[B */
    public static Object a(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.io.sentry.Y1$a) self).a;
                    if (o0 != null) { block = 3; continue; }
                case 1:
                    o0 = ((api.io.sentry.Y1$a) self).b;
                    if (o0 == null) { block = 3; continue; }
                case 2:
                    o0 = ((api.java.util.concurrent.Callable) o0).call();
                    o0 = bridge.Runtime.cast(o0, byte[].class);
                    ((api.io.sentry.Y1$a) self).a = o0;
                case 3:
                    o0 = ((api.io.sentry.Y1$a) self).a;
                    o0 = api.io.sentry.Y1$a.b(o0);
                    return o0;
            }
        }
    }
}
