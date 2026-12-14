package com.adguard.android.ui.fragment.statistics;

/** RecentActivityFragment.kt */
public final class RecentActivityFragment$b$b extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final long e;

    public RecentActivityFragment$b$b(long value) {
        super(1);
        this.e = value;
    }

    public final Boolean a(com.adguard.android.ui.fragment.statistics.RecentActivityFragment$b it) {
        kotlin.jvm.internal.p.g((Object) it, "it");
        long value = it.i();
        long value2 = this.e;
        int value3 = Long.compare(value, value2);
        if (value3 != 0) {
            return Boolean.valueOf(false);
        }
        return Boolean.valueOf(true);
    }

    public Object invoke(Object object) {
        com.adguard.android.ui.fragment.statistics.RecentActivityFragment$b item = (com.adguard.android.ui.fragment.statistics.RecentActivityFragment$b) object;
        Boolean item2 = this.a(item);
        return item2;
    }
}
