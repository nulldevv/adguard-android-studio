package lowered.com.adguard.android.ui.fragment.statistics;

/** FilterRequestsFragment.kt (com.adguard.android.ui.fragment.statistics.FilterRequestsFragment$e$g) */
public final class FilterRequestsFragment$e$g {
    /** Ld3/a; */
    public Object type;
    public int titleId;

    /** <init>(Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment;Ld3/a;I)V */
    public static void initialize(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o9 = null;
        int i2 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0;
        o0 = "this$0";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = "type";
        api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
        i2 = api.e.g.t3;
        o3 = api.com.adguard.android.ui.fragment.statistics.FilterRequestsFragment$e$g$a.$allocate();
        ((api.com.adguard.android.ui.fragment.statistics.FilterRequestsFragment$e$g$a) o3).$init(arg3, arg1, arg2);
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
        ((api.com.adguard.android.ui.fragment.statistics.FilterRequestsFragment$e$g) self).type = arg2;
        ((api.com.adguard.android.ui.fragment.statistics.FilterRequestsFragment$e$g) self).titleId = arg3;
        return;
    }
}
