package lowered.p2;

/** DefaultThreading.android.kt (p2.y) */
public final class DefaultThreading$y {
    /** Lp2/y$a; */
    public static Object d;
    /** Lkotlin/jvm/functions/Function2; */
    public Object onUncaughtError;
    /** LB6/a; */
    public Object timer;
    /** Lm6/g; */
    public Object handler;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.p2.DefaultThreading$a$y$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.p2.DefaultThreading$a$y$a) o0).$init(o1);
        api.p2.DefaultThreading$y.d = o0;
        return;
    }

    /** <init>(Lkotlin/jvm/functions/Function2;LB6/a;)V */
    public static void initialize(Object self, Object onUncaughtError, Object timer) throws Throwable {
        Object o0 = null;
        o0 = "onUncaughtError";
        api.kotlin.jvm.internal.Intrinsics.f(onUncaughtError, o0);
        o0 = "timer";
        api.kotlin.jvm.internal.Intrinsics.f(timer, o0);
        ((api.java.lang.Object) self).$init();
        ((api.p2.DefaultThreading$y) self).onUncaughtError = onUncaughtError;
        ((api.p2.DefaultThreading$y) self).timer = timer;
        onUncaughtError = api.p2.DefaultThreading$b$y$b.e;
        onUncaughtError = api.m6.h.a(onUncaughtError);
        ((api.p2.DefaultThreading$y) self).handler = onUncaughtError;
        return;
    }

    /** e(Lp2/r;LB6/a;)V */
    public static void e(Object arg1, Object arg2) throws Throwable {
        api.p2.DefaultThreading$y.h(arg1, arg2);
        return;
    }

    /** f(Lp2/y;LB6/a;)V */
    public static void f(Object arg1, Object arg2) throws Throwable {
        api.p2.DefaultThreading$y.g(arg1, arg2);
        return;
    }

    /** g(Lp2/y;LB6/a;)V */
    public static void g(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "this$0";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    o0 = "$block";
                    api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
                    arg1 = ((api.p2.DefaultThreading$y) arg1).onUncaughtError;
                case 1:
                    try {
                        ((api.B6.Functions$a) arg2).invoke();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    block = 4; continue;
                case 3:
                    arg2 = caughtError;
                    o0 = "main";
                    api.p2.DefaultThreading$m.a(arg2, o0, arg1);
                case 4:
                    return;
            }
        }
    }

    /** h(Lp2/r;LB6/a;)V */
    public static void h(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "$future";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        o0 = "$block";
        api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
        ((api.p2.Future) arg1).a(arg2);
        return;
    }

    /** a(LB6/a;)V */
    public static void a(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "block";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        o0 = ((api.p2.DefaultThreading$y) self).getHandler();
        o1 = api.p2.x.$allocate();
        ((api.p2.x) o1).$init(self, arg1);
        ((api.android.os.Handler) o0).post(o1);
        return;
    }

    /** b(LB6/a;)Ljava/lang/Object; */
    public static Object b(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "block";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    i0 = ((api.p2.DefaultThreading$y) self).c();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = ((api.B6.Functions$a) arg1).invoke();
                    return arg1;
                case 2:
                    o0 = api.p2.Future.$allocate();
                    ((api.p2.Future) o0).$init();
                    o1 = ((api.p2.DefaultThreading$y) self).getHandler();
                    o2 = api.p2.w.$allocate();
                    ((api.p2.w) o2).$init(o0, arg1);
                    ((api.android.os.Handler) o1).post(o2);
                    arg1 = ((api.p2.Future) o0).c();
                    return arg1;
            }
        }
    }

    /** c()Z */
    public static int c(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        o0 = api.android.os.Looper.myLooper();
        o1 = api.android.os.Looper.getMainLooper();
        i0 = api.kotlin.jvm.internal.Intrinsics.a(o0, o1);
        return i0;
    }

    /** d(JLB6/a;)Lp2/G; */
    public static Object d(Object self, long delayMillis, Object arg2) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = "block";
        api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
        o0 = ((api.p2.DefaultThreading$y) self).timer;
        o0 = ((api.B6.Functions$a) o0).invoke();
        o0 = bridge.Runtime.cast(o0, api.java.util.concurrent.ScheduledThreadPoolExecutor.class);
        oA1 = api.p2.DefaultThreading$p.d(o0, self, delayMillis, arg2);
        return oA1;
    }

    /** i()Landroid/os/Handler; */
    public static Object getHandler(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.p2.DefaultThreading$y) self).handler;
        o0 = ((api.m6.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.android.os.Handler.class);
        return o0;
    }
}
