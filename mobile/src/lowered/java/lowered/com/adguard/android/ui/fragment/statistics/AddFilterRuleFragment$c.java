package lowered.com.adguard.android.ui.fragment.statistics;

/** AddFilterRuleFragment.kt (com.adguard.android.ui.fragment.statistics.AddFilterRuleFragment$c) */
public final class AddFilterRuleFragment$c {
    public int text;

    /** <init>(I)V */
    public static void initialize(Object self, int text) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o8 = null;
        int i1 = 0, i3 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0;
        i1 = api.e.g.v3;
        o2 = api.com.adguard.android.ui.fragment.statistics.AddFilterRuleFragment$c$a.$allocate();
        ((api.com.adguard.android.ui.fragment.statistics.AddFilterRuleFragment$c$a) o2).$init(text);
        o4 = api.com.adguard.android.ui.fragment.statistics.AddFilterRuleFragment$c$b.$allocate();
        ((api.com.adguard.android.ui.fragment.statistics.AddFilterRuleFragment$c$b) o4).$init(text);
        i7 = 52;
        i8 = 0;
        o8 = null;
        i3 = 0;
        o3 = null;
        i5 = 0;
        o5 = null;
        i6 = 0;
        o6 = null;
        o0 = self;
        ((api.N4.RecyclerEntities$S) o0).$init(i1, o2, o3, o4, o5, i6, i7, o8);
        ((api.com.adguard.android.ui.fragment.statistics.AddFilterRuleFragment$c) self).text = text;
        return;
    }

    /** i(Lcom/adguard/android/ui/fragment/statistics/AddFilterRuleFragment$c;)I */
    public static int i(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.com.adguard.android.ui.fragment.statistics.AddFilterRuleFragment$c) arg1).text;
        return iA0;
    }
}
