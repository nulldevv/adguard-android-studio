package lowered.io.sentry.android.core;

/** io.sentry.android.core.L */
public final class L {

    /** a(Landroid/app/ApplicationExitInfo;)Ljava/io/InputStream; */
    public static Object a(Object arg1) throws Throwable {
        arg1 = ((api.android.app.ApplicationExitInfo) arg1).getTraceInputStream();
        return arg1;
    }
}
