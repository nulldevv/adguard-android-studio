package lowered.t2;

/** ExecutorServiceScheduler.kt (t2.a) */
public final class ExecutorServiceScheduler {
    /** Lkotlin/jvm/functions/Function1; */
    public Object run;

    /** <init>(Lkotlin/jvm/functions/Function1;)V */
    public static void initialize(Object self, Object run) throws Throwable {
        ((api.java.lang.Object) self).$init();
        ((api.t2.ExecutorServiceScheduler) self).run = run;
        return;
    }

    /** <init>(Lp2/O;)V */
    public static void initialize$2(Object self, Object executor) throws Throwable {
        Object o0 = null;
        o0 = "executor";
        api.kotlin.jvm.internal.Intrinsics.f(executor, o0);
        o0 = api.t2.ExecutorServiceScheduler$a.$allocate();
        ((api.t2.ExecutorServiceScheduler$a) o0).$init(executor);
        ((api.t2.ExecutorServiceScheduler) self).$init$2(o0);
        return;
    }

    /** a(LB6/a;)V */
    public static void a(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "block";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        o0 = ((api.t2.ExecutorServiceScheduler) self).run;
        ((api.kotlin.jvm.functions.Function1) o0).invoke(arg1);
        return;
    }
}
