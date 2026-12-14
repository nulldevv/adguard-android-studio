package com.adguard.android.ui.fragment.statistics;

/** AllApplicationsStatisticsFragment.kt */
public final class AllApplicationsStatisticsFragment$e$b$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function2 {
    public static final com.adguard.android.ui.fragment.statistics.AllApplicationsStatisticsFragment$e$b$a e;

    static {
        com.adguard.android.ui.fragment.statistics.AllApplicationsStatisticsFragment$e$b$a item = new com.adguard.android.ui.fragment.statistics.AllApplicationsStatisticsFragment$e$b$a();
        e = item;
    }

    public AllApplicationsStatisticsFragment$e$b$a() {
        super(2);
    }

    public final Boolean a(N4.S item, String query) {
        kotlin.jvm.internal.p.g((Object) item, "$this$filterWithNormalizedQuery");
        kotlin.jvm.internal.p.g((Object) query, "query");
        boolean flag = item instanceof com.adguard.android.ui.fragment.statistics.AllApplicationsStatisticsFragment$a;
        if (!flag) {
            return Boolean.valueOf(false);
        }
        com.adguard.android.ui.fragment.statistics.AllApplicationsStatisticsFragment$a item2 = (com.adguard.android.ui.fragment.statistics.AllApplicationsStatisticsFragment$a) item;
        String text = item2.i();
        boolean flag2 = N8.o.N((CharSequence) text, (CharSequence) query, true);
        if (flag2) {
            return Boolean.valueOf(true);
        }
        String text2 = item2.j();
        boolean flag3 = N8.o.N((CharSequence) text2, (CharSequence) query, true);
        if (!flag3) {
            return Boolean.valueOf(false);
        }
        return Boolean.valueOf(true);
    }

    public Object invoke(Object object, Object object2) {
        N4.S item = (N4.S) object;
        String text = (String) object2;
        Boolean item2 = this.a(item, text);
        return item2;
    }
}
