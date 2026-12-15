package lowered.com.adguard.android.ui.fragment.statistics;

/** RequestDetailsFragment.kt (com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$a) */
public final class RequestDetailsFragment$a {
    /** Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment; */
    public Object g;

    /** <init>(Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;LT2/c;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o9 = null;
        int i0 = 0, i2 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "filterRuleAction";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
                    ((api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$a) self).g = arg1;
                    o0 = ((api.T2.FilterRuleAction) arg2).Z();
                    o1 = api.T2.RuleType.Whitelist;
                    if (o0 != o1) { block = 3; continue; }
                case 1:
                    i0 = api.e.g.d4;
                case 2:
                    i2 = i0;
                    block = 4; continue;
                case 3:
                    i0 = api.e.g.e4;
                    block = 2; continue;
                case 4:
                    o3 = api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$a$a.$allocate();
                    ((api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$a$a) o3).$init(arg2, arg1);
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
                    return;
            }
        }
    }
}
