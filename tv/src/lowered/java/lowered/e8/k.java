package lowered.e8;

/** e8.k */
public final class k {
    /** Ljava/lang/Runnable; */
    public Object j;

    /** <init>(Ljava/lang/Runnable;JLe8/i;)V */
    public static void initialize(Object self, Object arg1, long arg2, Object arg3) throws Throwable {
        ((api.e8.h) self).$init(arg2, arg3);
        ((api.e8.k) self).j = arg1;
        return;
    }

    /** run()V */
    public static void run(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = ((api.e8.k) self).j;
                        ((api.java.lang.Runnable) o0).run();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    o0 = ((api.e8.h) self).i;
                    ((api.e8.i) o0).a();
                    return;
                case 2:
                    o0 = caughtError;
                    o1 = ((api.e8.h) self).i;
                    ((api.e8.i) o1).a();
                    throw (Throwable) o0;
            }
        }
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        long l2 = 0L;
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        o1 = "Task[";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = ((api.e8.k) self).j;
        o1 = api.X7.K.a(o1);
        ((api.java.lang.StringBuilder) o0).append(o1);
        i1 = 64;
        ((api.java.lang.StringBuilder) o0).append$2(i1);
        o1 = ((api.e8.k) self).j;
        o1 = api.X7.K.b(o1);
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = ", ";
        ((api.java.lang.StringBuilder) o0).append(o1);
        l2 = ((api.e8.h) self).e;
        ((api.java.lang.StringBuilder) o0).append(l2);
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = ((api.e8.h) self).i;
        ((api.java.lang.StringBuilder) o0).append$2(o1);
        i1 = 93;
        ((api.java.lang.StringBuilder) o0).append$2(i1);
        o0 = ((api.java.lang.StringBuilder) o0).$toString();
        return o0;
    }
}
