package lowered.com.adguard.android.ui.fragment.statistics;

/** RequestDetailsFragment.kt (com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$l) */
public final class RequestDetailsFragment$l {
    /** Landroid/graphics/drawable/Drawable; */
    public Object appIcon;
    public String appName;
    public long timestamp;
    public String packageName;
    /** Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment; */
    public Object k;

    /** <init>(Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;Landroid/graphics/drawable/Drawable;Ljava/lang/String;JILjava/lang/String;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, long arg4, int arg5, Object arg6) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null;
        int i1 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i13 = 0;
        long l0 = 0L, l3 = 0L;
        o9 = self;
        o10 = arg3;
        o11 = arg6;
        o0 = "appName";
        api.kotlin.jvm.internal.Intrinsics.g(o10, o0);
        o0 = "packageName";
        api.kotlin.jvm.internal.Intrinsics.g(o11, o0);
        o6 = arg1;
        ((api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$l) o9).k = o6;
        i8 = api.e.g.g4;
        o12 = api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$l$a.$allocate();
        o0 = o12;
        o1 = arg2;
        o2 = arg3;
        l3 = arg4;
        i5 = arg5;
        o7 = arg6;
        ((api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$l$a) o0).$init(o1, o2, l3, i5, o6, o7);
        i7 = 60;
        i13 = 0;
        o13 = null;
        i3 = 0;
        o3 = null;
        i4 = 0;
        o4 = null;
        i5 = 0;
        o5 = null;
        i6 = 0;
        o6 = null;
        o0 = self;
        i1 = i8;
        o2 = o12;
        o8 = o13;
        ((api.N4.RecyclerEntities$C) o0).$init(i1, o2, o3, o4, o5, i6, i7, o8);
        o0 = arg2;
        ((api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$l) o9).appIcon = o0;
        ((api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$l) o9).appName = o10;
        l0 = arg4;
        ((api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$l) o9).timestamp = l0;
        ((api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$l) o9).packageName = o11;
        return;
    }
}
