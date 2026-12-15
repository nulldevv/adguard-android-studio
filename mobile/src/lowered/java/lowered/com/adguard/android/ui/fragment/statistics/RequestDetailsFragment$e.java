package lowered.com.adguard.android.ui.fragment.statistics;

/** RequestDetailsFragment.kt (com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$e) */
public final class RequestDetailsFragment$e {
    /** Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$f; */
    public Object filteringRuleEntityConfiguration;
    public String ruleText;
    public String filterName;
    /** Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment; */
    public Object j;

    /** <init>(Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$f;Ljava/lang/String;Ljava/lang/String;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o9 = null;
        int i2 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0;
        o0 = "filteringRuleEntityConfiguration";
        api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
        o0 = "ruleText";
        api.kotlin.jvm.internal.Intrinsics.g(arg3, o0);
        o0 = "filterName";
        api.kotlin.jvm.internal.Intrinsics.g(arg4, o0);
        ((api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$e) self).j = arg1;
        i2 = api.e.g.h4;
        o3 = api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$e$a.$allocate();
        ((api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$e$a) o3).$init(arg2, arg1, arg4, arg3);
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
        ((api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$e) self).filteringRuleEntityConfiguration = arg2;
        ((api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$e) self).ruleText = arg3;
        ((api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$e) self).filterName = arg4;
        return;
    }
}
