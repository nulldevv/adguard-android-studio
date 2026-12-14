package lowered.io.sentry.android.core;

/** io.sentry.android.core.i0 */
public final class i0 {
    /** Landroid/os/Handler; */
    public Object a;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.android.os.Looper.getMainLooper();
        ((api.io.sentry.android.core.i0) self).$init(o0);
        return;
    }

    /** <init>(Landroid/os/Looper;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        ((api.java.lang.Object) self).$init();
        o0 = api.android.os.Handler.$allocate();
        ((api.android.os.Handler) o0).$init(arg1);
        ((api.io.sentry.android.core.i0) self).a = o0;
        return;
    }

    /** a()Ljava/lang/Thread; */
    public static Object a(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.android.core.i0) self).a;
        o0 = ((api.android.os.Handler) o0).getLooper();
        o0 = ((api.android.os.Looper) o0).getThread();
        return o0;
    }

    /** b(Ljava/lang/Runnable;)V */
    public static void b(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.android.core.i0) self).a;
        ((api.android.os.Handler) o0).post(arg1);
        return;
    }
}
