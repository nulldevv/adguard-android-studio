package lowered.com.adguard.android.ui.fragment.statistics;

/** RequestDetailsFragment.kt (com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$g) */
public final class RequestDetailsFragment$g {
    public int messageId;
    public int uid;
    public boolean globalRule;
    /** LH/w; */
    public Object firewallBlockingStrategy;
    /** Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment; */
    public Object k;

    /** <init>(Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;IIZLH/w;)V */
    public static void initialize(Object self, Object arg1, int arg2, int arg3, int arg4, Object arg5) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o9 = null;
        int i2 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0;
        o0 = "firewallBlockingStrategy";
        api.kotlin.jvm.internal.Intrinsics.g(arg5, o0);
        ((api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$g) self).k = arg1;
        i2 = api.e.g.i4;
        o0 = api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$g$a.$allocate();
        o3 = o0;
        i4 = arg2;
        i5 = arg4;
        o6 = arg1;
        o7 = arg5;
        i8 = arg3;
        ((api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$g$a) o3).$init(i4, i5, o6, o7, i8);
        i8 = 60;
        i9 = 0;
        o9 = null;
        i4 = 0;
        o4 = null;
        i5 = 0;
        o5 = null;
        i6 = 0;
        o6 = null;
        i7 = 0;
        o7 = null;
        o1 = self;
        ((api.N4.RecyclerEntities$S) o1).$init(i2, o3, o4, o5, o6, i7, i8, o9);
        ((api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$g) self).messageId = arg2;
        ((api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$g) self).uid = arg3;
        ((api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$g) self).globalRule = arg4;
        ((api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$g) self).firewallBlockingStrategy = arg5;
        return;
    }
}
