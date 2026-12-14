package lowered.androidx.profileinstaller;

/** androidx.profileinstaller.ProfileVerifier$Api33Impl */
public final class ProfileVerifier$Api33Impl {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** getPackageInfo(Landroid/content/pm/PackageManager;Landroid/content/Context;)Landroid/content/pm/PackageInfo; */
    public static Object getPackageInfo(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        long l0 = 0L;
        arg2 = ((api.android.content.Context) arg2).getPackageName();
        l0 = 0L;
        o0 = api.android.content.pm.PackageManager$PackageInfoFlags.of(l0);
        arg1 = ((api.android.content.pm.PackageManager) arg1).getPackageInfo(arg2, o0);
        return arg1;
    }
}
