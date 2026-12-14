package lowered.io.sentry.android.core;

/** io.sentry.android.core.ApplicationNotResponding */
public final class ApplicationNotResponding {
    /** Ljava/lang/Thread; */
    public Object e;

    /** <init>(Ljava/lang/String;Ljava/lang/Thread;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.java.lang.RuntimeException) self).$init(arg1);
        arg1 = "Thread must be provided.";
        arg1 = api.io.sentry.util.p.c(arg2, arg1);
        arg1 = bridge.Runtime.cast(arg1, api.java.lang.Thread.class);
        ((api.io.sentry.android.core.ApplicationNotResponding) self).e = arg1;
        arg1 = ((api.java.lang.Thread) arg1).getStackTrace();
        ((api.java.lang.Throwable) self).setStackTrace(arg1);
        return;
    }

    /** a()Ljava/lang/Thread; */
    public static Object a(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.android.core.ApplicationNotResponding) self).e;
        return o0;
    }
}
