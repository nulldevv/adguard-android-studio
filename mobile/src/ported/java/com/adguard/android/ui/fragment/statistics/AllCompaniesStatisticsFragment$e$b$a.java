package com.adguard.android.ui.fragment.statistics;

/** AllCompaniesStatisticsFragment.kt */
public final class AllCompaniesStatisticsFragment$e$b$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function2 {
    public static final com.adguard.android.ui.fragment.statistics.AllCompaniesStatisticsFragment$e$b$a e;

    static {
        com.adguard.android.ui.fragment.statistics.AllCompaniesStatisticsFragment$e$b$a item = new com.adguard.android.ui.fragment.statistics.AllCompaniesStatisticsFragment$e$b$a();
        e = item;
    }

    public AllCompaniesStatisticsFragment$e$b$a() {
        super(2);
    }

    public final Boolean a(N4.S item, String query) {
        kotlin.jvm.internal.p.g((Object) item, "$this$filterWithNormalizedQuery");
        kotlin.jvm.internal.p.g((Object) query, "query");
        boolean flag = item instanceof com.adguard.android.ui.fragment.statistics.AllCompaniesStatisticsFragment$a;
        if (!flag) {
            return Boolean.valueOf(false);
        }
        com.adguard.android.ui.fragment.statistics.AllCompaniesStatisticsFragment$a item2 = (com.adguard.android.ui.fragment.statistics.AllCompaniesStatisticsFragment$a) item;
        V2.b$a item3 = item2.i();
        String text = item3.c();
        boolean flag2 = N8.o.N((CharSequence) text, (CharSequence) query, true);
        return Boolean.valueOf(flag2);
    }

    public Object invoke(Object object, Object object2) {
        N4.S item = (N4.S) object;
        String text = (String) object2;
        Boolean item2 = this.a(item, text);
        return item2;
    }
}
