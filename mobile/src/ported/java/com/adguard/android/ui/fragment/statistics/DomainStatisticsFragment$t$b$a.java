package com.adguard.android.ui.fragment.statistics;

/** DomainStatisticsFragment.kt */
public final class DomainStatisticsFragment$t$b$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function2 {
    public static final com.adguard.android.ui.fragment.statistics.DomainStatisticsFragment$t$b$a e;

    static {
        com.adguard.android.ui.fragment.statistics.DomainStatisticsFragment$t$b$a item = new com.adguard.android.ui.fragment.statistics.DomainStatisticsFragment$t$b$a();
        e = item;
    }

    public DomainStatisticsFragment$t$b$a() {
        super(2);
    }

    public final Boolean a(N4.S item, int value) {
        kotlin.jvm.internal.p.g((Object) item, "$this$hideIf");
        boolean flag = item instanceof com.adguard.android.ui.fragment.statistics.DomainStatisticsFragment$m;
        if (!flag) {
            boolean flag2 = item instanceof com.adguard.android.ui.fragment.statistics.DomainStatisticsFragment$a;
            if (!flag2) {
                boolean flag3 = item instanceof com.adguard.android.ui.fragment.statistics.DomainStatisticsFragment$g;
                if (!flag3) {
                    return Boolean.valueOf(true);
                }
                return Boolean.valueOf(false);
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
