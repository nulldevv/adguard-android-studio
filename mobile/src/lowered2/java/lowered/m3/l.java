package lowered.m3;

/** m3.l */
public final class l {
    /** Lm3/l; */
    public static Object e;
    /** LC3/n; */
    public static Object i;
    /** Lkotlin/jvm/functions/Function2; */
    public static Object j;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.m3.l.$allocate();
        ((api.m3.l) o0).$init();
        api.m3.l.e = o0;
        o0 = api.C3.q.a;
        o1 = api.m3.l.class;
        o1 = api.kotlin.jvm.internal.H.b(o1);
        o0 = ((api.C3.q) o0).b(o1);
        api.m3.l.i = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** a(Lkotlin/jvm/functions/Function2;)V */
    public static void a(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "handler";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = api.m3.l.i;
        o1 = "Initializing exception handler";
        ((api.C3.n) o0).info(o1);
        api.m3.l.j = arg1;
        arg1 = api.m3.l.e;
        api.java.lang.Thread.setDefaultUncaughtExceptionHandler(arg1);
        return;
    }

    /** uncaughtException(Ljava/lang/Thread;Ljava/lang/Throwable;)V */
    public static void uncaughtException(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "thread";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = "ex";
                    api.kotlin.jvm.internal.p.g(arg2, o0);
                    o0 = api.m3.l.i;
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Thread: ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append$2(arg1);
                    o2 = "; Uncaught exception";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.C3.n) o0).error(o1, arg2);
                    o0 = api.m3.l.j;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = "handler";
                    api.kotlin.jvm.internal.p.x(o0);
                    i0 = 0;
                    o0 = null;
                case 2:
                    ((api.kotlin.jvm.functions.Function2) o0).invoke(arg1, arg2);
                    return;
            }
        }
    }
}
