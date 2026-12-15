package lowered.com.adguard.android.ui.fragment.tv.protection.adblocking;

/** TvDialogAllowlistFragment.kt (com.adguard.android.ui.fragment.tv.protection.adblocking.TvDialogAllowlistFragment$b) */
public final class TvDialogAllowlistFragment$b {
    public String host;
    /** Ly4/a; */
    public Object enabled;
    /** Lcom/adguard/android/ui/fragment/tv/protection/adblocking/TvDialogAllowlistFragment; */
    public Object i;

    /** <init>(Lcom/adguard/android/ui/fragment/tv/protection/adblocking/TvDialogAllowlistFragment;Ljava/lang/String;Ly4/a;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o7 = null;
        int i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0;
        o0 = "host";
        api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
        o0 = "enabled";
        api.kotlin.jvm.internal.Intrinsics.f(arg3, o0);
        ((api.com.adguard.android.ui.fragment.tv.protection.adblocking.TvDialogAllowlistFragment$b) self).i = arg1;
        o2 = api.com.adguard.android.ui.fragment.tv.protection.adblocking.TvDialogAllowlistFragment$b$a.$allocate();
        ((api.com.adguard.android.ui.fragment.tv.protection.adblocking.TvDialogAllowlistFragment$b$a) o2).$init(arg2, arg3, arg1);
        i6 = 14;
        i7 = 0;
        o7 = null;
        i3 = 0;
        o3 = null;
        i4 = 0;
        o4 = null;
        i5 = 0;
        o5 = null;
        o1 = self;
        ((api.N1.TvRecyclerEntities$b) o1).$init(o2, o3, o4, o5, i6, o7);
        ((api.com.adguard.android.ui.fragment.tv.protection.adblocking.TvDialogAllowlistFragment$b) self).host = arg2;
        ((api.com.adguard.android.ui.fragment.tv.protection.adblocking.TvDialogAllowlistFragment$b) self).enabled = arg3;
        return;
    }

    /** <init>(Lcom/adguard/android/ui/fragment/tv/protection/adblocking/TvDialogAllowlistFragment;Ljava/lang/String;Z)V */
    public static void initialize$2(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null, oA3 = null;
        o0 = "host";
        api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
        o0 = api.y4.Holder.$allocate();
        oA3 = api.java.lang.Boolean.valueOf(arg3);
        ((api.y4.Holder) o0).$init(oA3);
        ((api.com.adguard.android.ui.fragment.tv.protection.adblocking.TvDialogAllowlistFragment$b) self).$init(arg1, arg2, o0);
        return;
    }
}
