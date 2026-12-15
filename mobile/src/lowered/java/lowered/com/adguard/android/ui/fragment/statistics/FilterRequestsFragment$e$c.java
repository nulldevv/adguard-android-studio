package lowered.com.adguard.android.ui.fragment.statistics;

/** FilterRequestsFragment.kt (com.adguard.android.ui.fragment.statistics.FilterRequestsFragment$e$c) */
public final class FilterRequestsFragment$e$c {
    public int titleId;
    /** Lt7/a; */
    public Object onClick;

    /** <init>(ILt7/a;)V */
    public static void initialize(Object self, int titleId, Object onClick) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o9 = null;
        int i2 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0;
        o0 = "onClick";
        api.kotlin.jvm.internal.Intrinsics.g(onClick, o0);
        i2 = api.e.g.r3;
        o3 = api.com.adguard.android.ui.fragment.statistics.FilterRequestsFragment$e$c$a.$allocate();
        ((api.com.adguard.android.ui.fragment.statistics.FilterRequestsFragment$e$c$a) o3).$init(titleId, onClick);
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
        ((api.com.adguard.android.ui.fragment.statistics.FilterRequestsFragment$e$c) self).titleId = titleId;
        ((api.com.adguard.android.ui.fragment.statistics.FilterRequestsFragment$e$c) self).onClick = onClick;
        return;
    }
}
