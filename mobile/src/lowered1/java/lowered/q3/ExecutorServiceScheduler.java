package lowered.q3;

/** ExecutorServiceScheduler.kt (q3.a) */
public final class ExecutorServiceScheduler {
    /** Lkotlin/jvm/functions/Function1; */
    public Object run;

    /** <init>(Lkotlin/jvm/functions/Function1;)V */
    public static void initialize(Object self, Object run) throws Throwable {
        ((api.java.lang.Object) self).$init();
        ((api.q3.ExecutorServiceScheduler) self).run = run;
        return;
    }

    /** <init>(Lm3/P;)V */
    public static void initialize$2(Object self, Object executor) throws Throwable {
        Object o0 = null;
        o0 = "executor";
        api.kotlin.jvm.internal.Intrinsics.g(executor, o0);
        o0 = api.q3.ExecutorServiceScheduler$a.$allocate();
        ((api.q3.ExecutorServiceScheduler$a) o0).$init(executor);
        ((api.q3.ExecutorServiceScheduler) self).$init$2(o0);
        return;
    }

    /** a(Lt7/a;)V */
    public static void a(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "block";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = ((api.q3.ExecutorServiceScheduler) self).run;
        ((api.kotlin.jvm.functions.Function1) o0).invoke(arg1);
        return;
    }
}
