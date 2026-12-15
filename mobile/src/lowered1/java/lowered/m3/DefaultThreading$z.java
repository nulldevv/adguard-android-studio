package lowered.m3;

/** DefaultThreading.android.kt (m3.z) */
public final class DefaultThreading$z {
    /** Lm3/z$a; */
    public static Object d;
    /** Lkotlin/jvm/functions/Function2; */
    public Object onUncaughtError;
    /** Lt7/a; */
    public Object timer;
    /** Le7/g; */
    public Object handler;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.m3.DefaultThreading$a$z$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.m3.DefaultThreading$a$z$a) o0).$init(o1);
        api.m3.DefaultThreading$z.d = o0;
        return;
    }

    /** <init>(Lkotlin/jvm/functions/Function2;Lt7/a;)V */
    public static void initialize(Object self, Object onUncaughtError, Object timer) throws Throwable {
        Object o0 = null;
        o0 = "onUncaughtError";
        api.kotlin.jvm.internal.Intrinsics.g(onUncaughtError, o0);
        o0 = "timer";
        api.kotlin.jvm.internal.Intrinsics.g(timer, o0);
        ((api.java.lang.Object) self).$init();
        ((api.m3.DefaultThreading$z) self).onUncaughtError = onUncaughtError;
        ((api.m3.DefaultThreading$z) self).timer = timer;
        onUncaughtError = api.m3.DefaultThreading$b$z$b.e;
        onUncaughtError = api.e7.h.b(onUncaughtError);
        ((api.m3.DefaultThreading$z) self).handler = onUncaughtError;
        return;
    }

    /** e(Lm3/s;Lt7/a;)V */
    public static void e(Object arg1, Object arg2) throws Throwable {
        api.m3.DefaultThreading$z.h(arg1, arg2);
        return;
    }

    /** f(Lm3/z;Lt7/a;)V */
    public static void f(Object arg1, Object arg2) throws Throwable {
        api.m3.DefaultThreading$z.g(arg1, arg2);
        return;
    }

    /** g(Lm3/z;Lt7/a;)V */
    public static void g(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "this$0";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = "$block";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
                    arg1 = ((api.m3.DefaultThreading$z) arg1).onUncaughtError;
                case 1:
                    try {
                        ((api.t7.Functions$a) arg2).invoke();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    block = 4; continue;
                case 3:
                    arg2 = caughtError;
                    o0 = "main";
                    api.m3.DefaultThreading$n.a(arg2, o0, arg1);
                case 4:
                    return;
            }
        }
    }

    /** h(Lm3/s;Lt7/a;)V */
    public static void h(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "$future";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = "$block";
        api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
        ((api.m3.Future) arg1).a(arg2);
        return;
    }

    /** a(JLt7/a;)Lm3/H; */
    public static Object a(Object self, long delayMillis, Object arg2) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = "block";
        api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
        o0 = ((api.m3.DefaultThreading$z) self).timer;
        o0 = ((api.t7.Functions$a) o0).invoke();
        o0 = bridge.Runtime.cast(o0, api.java.util.concurrent.ScheduledThreadPoolExecutor.class);
        oA1 = api.m3.DefaultThreading$q.d(o0, self, delayMillis, arg2);
        return oA1;
    }

    /** b(Lt7/a;)Ljava/lang/Object; */
    public static Object b(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "block";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    i0 = ((api.m3.DefaultThreading$z) self).c();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = ((api.t7.Functions$a) arg1).invoke();
                    return arg1;
                case 2:
                    o0 = api.m3.Future.$allocate();
                    ((api.m3.Future) o0).$init();
                    o1 = ((api.m3.DefaultThreading$z) self).getHandler();
                    o2 = api.m3.x.$allocate();
                    ((api.m3.x) o2).$init(o0, arg1);
                    ((api.android.os.Handler) o1).post(o2);
                    arg1 = ((api.m3.Future) o0).c();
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
        i0 = api.kotlin.jvm.internal.Intrinsics.b(o0, o1);
        return i0;
    }

    /** d(Lt7/a;)V */
    public static void d(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "block";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = ((api.m3.DefaultThreading$z) self).getHandler();
        o1 = api.m3.y.$allocate();
        ((api.m3.y) o1).$init(self, arg1);
        ((api.android.os.Handler) o0).post(o1);
        return;
    }

    /** i()Landroid/os/Handler; */
    public static Object getHandler(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.m3.DefaultThreading$z) self).handler;
        o0 = ((api.e7.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.android.os.Handler.class);
        return o0;
    }
}
