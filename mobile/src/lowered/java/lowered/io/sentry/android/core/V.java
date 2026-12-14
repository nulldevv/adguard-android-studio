package lowered.io.sentry.android.core;

/** io.sentry.android.core.V */
public final class V {

    /** a(Landroid/content/pm/PackageManager;Ljava/lang/String;Landroid/content/pm/PackageManager$ApplicationInfoFlags;)Landroid/content/pm/ApplicationInfo; */
    public static Object a(Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = ((api.android.content.pm.PackageManager) arg1).getApplicationInfo(arg2, arg3);
        return arg1;
    }
}
