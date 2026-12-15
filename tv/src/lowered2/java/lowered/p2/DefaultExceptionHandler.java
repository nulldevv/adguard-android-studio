package lowered.p2;

/** DefaultExceptionHandler.kt (p2.k) */
public final class DefaultExceptionHandler {
    /** Lp2/k; */
    public static Object e;
    /** LF2/n; */
    public static Object LOG;
    /** Lkotlin/jvm/functions/Function2; */
    public static Object handler;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.p2.DefaultExceptionHandler.$allocate();
        ((api.p2.DefaultExceptionHandler) o0).$init();
        api.p2.DefaultExceptionHandler.e = o0;
        o0 = api.F2.LoggerFactory.a;
        o1 = api.p2.DefaultExceptionHandler.class;
        o1 = api.kotlin.jvm.internal.Reflection.b(o1);
        o0 = ((api.F2.LoggerFactory) o0).b(o1);
        api.p2.DefaultExceptionHandler.LOG = o0;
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
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        o0 = api.p2.DefaultExceptionHandler.LOG;
        o1 = "Initializing exception handler";
        ((api.F2.Logger) o0).info(o1);
        api.p2.DefaultExceptionHandler.handler = arg1;
        arg1 = api.p2.DefaultExceptionHandler.e;
        api.java.lang.Thread.setDefaultUncaughtExceptionHandler(arg1);
        return;
    }

    /** uncaughtException(Ljava/lang/Thread;Ljava/lang/Throwable;)V */
    public static void uncaughtException(Object self, Object thread, Object ex) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "thread";
                    api.kotlin.jvm.internal.Intrinsics.f(thread, o0);
                    o0 = "ex";
                    api.kotlin.jvm.internal.Intrinsics.f(ex, o0);
                    o0 = api.p2.DefaultExceptionHandler.LOG;
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Thread: ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append$2(thread);
                    o2 = "; Uncaught exception";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.F2.Logger) o0).error(o1, ex);
                    o0 = api.p2.DefaultExceptionHandler.handler;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = "handler";
                    api.kotlin.jvm.internal.Intrinsics.w(o0);
                    i0 = 0;
                    o0 = null;
                case 2:
                    ((api.kotlin.jvm.functions.Function2) o0).invoke(thread, ex);
                    return;
            }
        }
    }
}
