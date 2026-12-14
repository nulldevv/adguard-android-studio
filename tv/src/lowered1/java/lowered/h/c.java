package lowered.h;

/** h.c */
public final class c {

    /** a(Landroid/content/pm/PackageManager;Landroid/content/pm/ApplicationInfo;Landroid/content/res/Configuration;)Landroid/content/res/Resources; */
    public static Object a(Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = ((api.android.content.pm.PackageManager) arg1).getResourcesForApplication(arg2, arg3);
        return arg1;
    }
}
