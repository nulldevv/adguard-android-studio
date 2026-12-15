package lowered.io.sentry.android.replay.util;

/** MainLooperHandler.kt (io.sentry.android.replay.util.i) */
public final class MainLooperHandler {
    /** Landroid/os/Handler; */
    public Object handler;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        i0 = 0;
        o0 = null;
        i1 = 1;
        ((api.io.sentry.android.replay.util.MainLooperHandler) self).$init(o0, i1, o0);
        return;
    }

    /** <init>(Landroid/os/Looper;)V */
    public static void initialize$2(Object self, Object looper) throws Throwable {
        Object o0 = null;
        o0 = "looper";
        api.kotlin.jvm.internal.Intrinsics.g(looper, o0);
        ((api.java.lang.Object) self).$init();
        o0 = api.android.os.Handler.$allocate();
        ((api.android.os.Handler) o0).$init(looper);
        ((api.io.sentry.android.replay.util.MainLooperHandler) self).handler = o0;
        return;
    }

    /** <init>(Landroid/os/Looper;ILkotlin/jvm/internal/h;)V */
    public static void initialize$3(Object self, Object arg1, int arg2, Object arg3) throws Throwable {
        Object oA2 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg2 = arg2 & 1;
                    if (arg2 == 0) { block = 2; continue; }
                case 1:
                    arg1 = api.android.os.Looper.getMainLooper();
                    oA2 = "getMainLooper()";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, oA2);
                case 2:
                    ((api.io.sentry.android.replay.util.MainLooperHandler) self).$init(arg1);
                    return;
            }
        }
    }

    /** a()Landroid/os/Handler; */
    public static Object getHandler(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.android.replay.util.MainLooperHandler) self).handler;
        return o0;
    }

    /** b(Ljava/lang/Runnable;)V */
    public static void b(Object self, Object runnable) throws Throwable {
        Object o0 = null;
        o0 = "runnable";
        api.kotlin.jvm.internal.Intrinsics.g(runnable, o0);
        o0 = ((api.io.sentry.android.replay.util.MainLooperHandler) self).handler;
        ((api.android.os.Handler) o0).post(runnable);
        return;
    }
}
