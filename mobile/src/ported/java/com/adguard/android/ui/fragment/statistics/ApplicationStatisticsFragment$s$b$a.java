package com.adguard.android.ui.fragment.statistics;

/** ApplicationStatisticsFragment.kt */
public final class ApplicationStatisticsFragment$s$b$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function2 {
    public static final com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment$s$b$a e;

    static {
        com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment$s$b$a item = new com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment$s$b$a();
        e = item;
    }

    public ApplicationStatisticsFragment$s$b$a() {
        super(2);
    }

    public final Boolean a(N4.S item, int value) {
        kotlin.jvm.internal.p.g((Object) item, "$this$hideIf");
        return Boolean.TRUE;
    }

    public Object invoke(Object object, Object object2) {
        N4.S item = (N4.S) object;
        Number number = (Number) object2;
        int value = number.intValue();
        Boolean item2 = this.a(item, value);
        return item2;
    }
}
