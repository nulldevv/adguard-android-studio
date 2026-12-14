package com.adguard.android.ui.fragment.statistics;

/** SubdomainStatisticsFragment.kt */
public final class SubdomainStatisticsFragment$p$b$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function2 {
    public static final com.adguard.android.ui.fragment.statistics.SubdomainStatisticsFragment$p$b$a e;

    static {
        com.adguard.android.ui.fragment.statistics.SubdomainStatisticsFragment$p$b$a item = new com.adguard.android.ui.fragment.statistics.SubdomainStatisticsFragment$p$b$a();
        e = item;
    }

    public SubdomainStatisticsFragment$p$b$a() {
        super(2);
    }

    public final Boolean a(N4.S item, int value) {
        kotlin.jvm.internal.p.g((Object) item, "$this$hideIf");
        boolean flag = item instanceof com.adguard.android.ui.fragment.statistics.SubdomainStatisticsFragment$a;
        if (!flag) {
            boolean flag2 = item instanceof com.adguard.android.ui.fragment.statistics.SubdomainStatisticsFragment$g;
            if (!flag2) {
                return Boolean.valueOf(true);
            }
            return Boolean.valueOf(false);
        }
        return Boolean.valueOf(false);
    }

    public Object invoke(Object object, Object object2) {
        N4.S item = (N4.S) object;
        Number number = (Number) object2;
        int value = number.intValue();
        Boolean item2 = this.a(item, value);
        return item2;
    }
}
