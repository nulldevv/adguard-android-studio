package lowered.com.adguard.android.ui.fragment.statistics;

/** RecentActivityFragment.kt (com.adguard.android.ui.fragment.statistics.RecentActivityFragment$b) */
public final class RecentActivityFragment$b {
    public long eventId;
    public String packageName;
    public String title;
    public String summary;
    /** LV2/l$j; */
    public Object viewState;
    public long startedTime;
    public boolean highContrastTheme;
    public boolean isFailed;
    /** Lcom/adguard/android/ui/fragment/statistics/RecentActivityFragment; */
    public Object o;

    /** <init>(Lcom/adguard/android/ui/fragment/statistics/RecentActivityFragment;JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;LV2/l$j;JZZ)V */
    public static void initialize(Object self, Object arg1, long arg2, Object arg3, Object arg4, Object arg5, Object arg6, long arg7, int arg8, int arg9) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o16 = null, o18 = null, o19 = null;
        int i0 = 0, i1 = 0, i3 = 0, i6 = 0, i7 = 0, i10 = 0, i11 = 0, i12 = 0, i17 = 0, i18 = 0, i19 = 0;
        long l0 = 0L, l7 = 0L, l14 = 0L, l15 = 0L, l20 = 0L;
        o9 = self;
        l7 = arg2;
        o6 = arg3;
        o5 = arg6;
        o0 = "packageName";
        api.kotlin.jvm.internal.Intrinsics.g(o6, o0);
        o0 = "viewState";
        api.kotlin.jvm.internal.Intrinsics.g(o5, o0);
        o0 = arg1;
        ((api.com.adguard.android.ui.fragment.statistics.RecentActivityFragment$b) o9).o = o0;
        i1 = api.e.g.a4;
        o2 = api.com.adguard.android.ui.fragment.statistics.RecentActivityFragment$b$a.$allocate();
        o10 = o2;
        o11 = arg1;
        o12 = arg3;
        o13 = arg5;
        l14 = arg7;
        o16 = arg4;
        i17 = arg9;
        o18 = arg6;
        i19 = arg8;
        l20 = arg2;
        ((api.com.adguard.android.ui.fragment.statistics.RecentActivityFragment$b$a) o10).$init(o11, o12, o13, l14, o16, i17, o18, i19, l20);
        o4 = api.com.adguard.android.ui.fragment.statistics.RecentActivityFragment$b$b.$allocate();
        ((api.com.adguard.android.ui.fragment.statistics.RecentActivityFragment$b$b) o4).$init(l7);
        o19 = api.com.adguard.android.ui.fragment.statistics.RecentActivityFragment$b$c.$allocate();
        o10 = o19;
        o11 = arg3;
        o12 = arg4;
        o14 = arg6;
        l15 = arg7;
        i17 = arg8;
        i18 = arg9;
        ((api.com.adguard.android.ui.fragment.statistics.RecentActivityFragment$b$c) o10).$init(o11, o12, o13, o14, l15, i17, i18);
        i10 = 36;
        i11 = 0;
        o11 = null;
        i3 = 0;
        o3 = null;
        i12 = 0;
        o12 = null;
        o0 = self;
        o13 = o5;
        o5 = o19;
        o14 = o6;
        i6 = i12;
        i7 = i10;
        o8 = o11;
        ((api.N4.RecyclerEntities$C) o0).$init(i1, o2, o3, o4, o5, i6, i7, o8);
        l0 = arg2;
        ((api.com.adguard.android.ui.fragment.statistics.RecentActivityFragment$b) o9).eventId = l0;
        ((api.com.adguard.android.ui.fragment.statistics.RecentActivityFragment$b) o9).packageName = o14;
        o0 = arg4;
        ((api.com.adguard.android.ui.fragment.statistics.RecentActivityFragment$b) o9).title = o0;
        o0 = arg5;
        ((api.com.adguard.android.ui.fragment.statistics.RecentActivityFragment$b) o9).summary = o0;
        ((api.com.adguard.android.ui.fragment.statistics.RecentActivityFragment$b) o9).viewState = o13;
        l0 = arg7;
        ((api.com.adguard.android.ui.fragment.statistics.RecentActivityFragment$b) o9).startedTime = l0;
        i0 = arg8;
        ((api.com.adguard.android.ui.fragment.statistics.RecentActivityFragment$b) o9).highContrastTheme = i0;
        i0 = arg9;
        ((api.com.adguard.android.ui.fragment.statistics.RecentActivityFragment$b) o9).isFailed = i0;
        return;
    }

    /** i()J */
    public static long getEventId(Object self) throws Throwable {
        long l0 = 0L;
        l0 = ((api.com.adguard.android.ui.fragment.statistics.RecentActivityFragment$b) self).eventId;
        return l0;
    }

    /** j()Z */
    public static int getHighContrastTheme(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.adguard.android.ui.fragment.statistics.RecentActivityFragment$b) self).highContrastTheme;
        return i0;
    }

    /** k()Ljava/lang/String; */
    public static Object getPackageName(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.statistics.RecentActivityFragment$b) self).packageName;
        return o0;
    }

    /** l()J */
    public static long getStartedTime(Object self) throws Throwable {
        long l0 = 0L;
        l0 = ((api.com.adguard.android.ui.fragment.statistics.RecentActivityFragment$b) self).startedTime;
        return l0;
    }

    /** m()Ljava/lang/String; */
    public static Object getSummary(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.statistics.RecentActivityFragment$b) self).summary;
        return o0;
    }

    /** n()Ljava/lang/String; */
    public static Object getTitle(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.statistics.RecentActivityFragment$b) self).title;
        return o0;
    }

    /** o()LV2/l$j; */
    public static Object getViewState(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.statistics.RecentActivityFragment$b) self).viewState;
        return o0;
    }

    /** p()Z */
    public static int isFailed(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.adguard.android.ui.fragment.statistics.RecentActivityFragment$b) self).isFailed;
        return i0;
    }
}
