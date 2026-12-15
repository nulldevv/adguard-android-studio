package lowered.L3;

/** WorkManagerConfigurationProvider.kt (L3.d$b) */
public final class WorkManagerConfigurationProvider$b {

    /** a(Ljava/lang/Throwable;)V */
    public static void a(Object arg1) throws Throwable {
        api.L3.WorkManagerConfigurationProvider$b.d(arg1);
        return;
    }

    /** b(Ljava/lang/Throwable;)V */
    public static void b(Object arg1) throws Throwable {
        api.L3.WorkManagerConfigurationProvider$b.c(arg1);
        return;
    }

    /** c(Ljava/lang/Throwable;)V */
    public static void c(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "it";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = api.L3.WorkManagerConfigurationProvider$a.a();
        o1 = "Exception caused when trying to initialize WorkManager";
        ((api.C3.AsyncLoggerDecorator) o0).error(o1, arg1);
        return;
    }

    /** d(Ljava/lang/Throwable;)V */
    public static void d(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "it";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = api.L3.WorkManagerConfigurationProvider$a.a();
        o1 = "Exception caused when trying to schedule WorkRequests";
        ((api.C3.AsyncLoggerDecorator) o0).error(o1, arg1);
        return;
    }

    /** e(LL3/d;)Landroidx/work/Configuration; */
    public static Object e(Object arg1) throws Throwable {
        Object o0 = null;
        arg1 = api.androidx.work.Configuration$Builder.$allocate();
        ((api.androidx.work.Configuration$Builder) arg1).$init();
        o0 = api.L3.e.$allocate();
        ((api.L3.e) o0).$init();
        arg1 = ((api.androidx.work.Configuration$Builder) arg1).setInitializationExceptionHandler(o0);
        o0 = api.L3.f.$allocate();
        ((api.L3.f) o0).$init();
        arg1 = ((api.androidx.work.Configuration$Builder) arg1).setSchedulingExceptionHandler(o0);
        arg1 = ((api.androidx.work.Configuration$Builder) arg1).build();
        return arg1;
    }
}
