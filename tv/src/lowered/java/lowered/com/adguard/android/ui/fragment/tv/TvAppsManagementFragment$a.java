package lowered.com.adguard.android.ui.fragment.tv;

/** TvAppsManagementFragment.kt (com.adguard.android.ui.fragment.tv.TvAppsManagementFragment$a) */
public final class TvAppsManagementFragment$a {
    /** Lb2/e$c; */
    public Object app;
    /** Ly4/a; */
    public Object enabled;
    /** Lcom/adguard/android/ui/fragment/tv/TvAppsManagementFragment; */
    public Object i;

    /** <init>(Lcom/adguard/android/ui/fragment/tv/TvAppsManagementFragment;Lb2/e$c;Ly4/a;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null, o5 = null, o6 = null, o8 = null;
        int i2 = 0, i4 = 0, i7 = 0, i8 = 0;
        o0 = "app";
        api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
        o0 = "enabled";
        api.kotlin.jvm.internal.Intrinsics.f(arg3, o0);
        ((api.com.adguard.android.ui.fragment.tv.TvAppsManagementFragment$a) self).i = arg1;
        i2 = api.e.f.m0;
        o3 = api.com.adguard.android.ui.fragment.tv.TvAppsManagementFragment$a$a.$allocate();
        ((api.com.adguard.android.ui.fragment.tv.TvAppsManagementFragment$a$a) o3).$init(arg2, arg1, arg3);
        o5 = api.com.adguard.android.ui.fragment.tv.TvAppsManagementFragment$a$b.$allocate();
        ((api.com.adguard.android.ui.fragment.tv.TvAppsManagementFragment$a$b) o5).$init(arg2);
        o6 = api.com.adguard.android.ui.fragment.tv.TvAppsManagementFragment$a$c.$allocate();
        ((api.com.adguard.android.ui.fragment.tv.TvAppsManagementFragment$a$c) o6).$init(arg3, arg2);
        i7 = 4;
        i8 = 0;
        o8 = null;
        i4 = 0;
        o4 = null;
        o1 = self;
        ((api.N1.TvRecyclerEntities$a) o1).$init(i2, o3, o4, o5, o6, i7, o8);
        ((api.com.adguard.android.ui.fragment.tv.TvAppsManagementFragment$a) self).app = arg2;
        ((api.com.adguard.android.ui.fragment.tv.TvAppsManagementFragment$a) self).enabled = arg3;
        return;
    }

    /** g(Lcom/adguard/android/ui/fragment/tv/TvAppsManagementFragment$a;)Lb2/e$c; */
    public static Object g(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.tv.TvAppsManagementFragment$a) arg1).app;
        return arg1;
    }

    /** h(Lcom/adguard/android/ui/fragment/tv/TvAppsManagementFragment$a;)Ly4/a; */
    public static Object h(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.tv.TvAppsManagementFragment$a) arg1).enabled;
        return arg1;
    }
}
