package lowered.g6;

/** g6.b$a */
public final class b$a {
    /** Lb6/c; */
    public Object e;
    /** LY5/a; */
    public Object i;
    /** Lb6/c; */
    public Object j;
    /** Lg6/b$c; */
    public Object k;
    public volatile boolean l;

    /** <init>(Lg6/b$c;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        ((api.X5.g$b) self).$init();
        ((api.g6.b$a) self).k = arg1;
        arg1 = api.b6.c.$allocate();
        ((api.b6.c) arg1).$init();
        ((api.g6.b$a) self).e = arg1;
        o0 = api.Y5.a.$allocate();
        ((api.Y5.a) o0).$init();
        ((api.g6.b$a) self).i = o0;
        o1 = api.b6.c.$allocate();
        ((api.b6.c) o1).$init();
        ((api.g6.b$a) self).j = o1;
        ((api.b6.c) o1).b(arg1);
        ((api.b6.c) o1).b(o0);
        return;
    }

    /** b(Ljava/lang/Runnable;)LY5/b; */
    public static Object b(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o4 = null, o5 = null;
        int i0 = 0;
        long l2 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.g6.b$a) self).l;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = api.b6.b.INSTANCE;
                    return arg1;
                case 2:
                    o0 = ((api.g6.b$a) self).k;
                    o4 = api.java.util.concurrent.TimeUnit.MILLISECONDS;
                    o5 = ((api.g6.b$a) self).e;
                    l2 = 0L;
                    o1 = arg1;
                    arg1 = ((api.g6.g) o0).f(o1, l2, o4, o5);
                    return arg1;
            }
        }
    }

    /** c(Ljava/lang/Runnable;JLjava/util/concurrent/TimeUnit;)LY5/b; */
    public static Object c(Object self, Object arg1, long arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o4 = null, o5 = null;
        int i0 = 0;
        long l2 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.g6.b$a) self).l;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = api.b6.b.INSTANCE;
                    return arg1;
                case 2:
                    o0 = ((api.g6.b$a) self).k;
                    o5 = ((api.g6.b$a) self).i;
                    o1 = arg1;
                    l2 = arg2;
                    o4 = arg3;
                    arg1 = ((api.g6.g) o0).f(o1, l2, o4, o5);
                    return arg1;
            }
        }
    }

    /** dispose()V */
    public static void dispose(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.g6.b$a) self).l;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    i0 = 1;
                    ((api.g6.b$a) self).l = i0;
                    o0 = ((api.g6.b$a) self).j;
                    ((api.b6.c) o0).dispose();
                case 2:
                    return;
            }
        }
    }
}
