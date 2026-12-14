package com.adguard.android.management.filtering;

/** FilteringManagerImpl.kt */
public final class b$l extends kotlin.jvm.internal.r implements t7.a {
    public final com.adguard.android.management.filtering.b e;

    public b$l(com.adguard.android.management.filtering.b item) {
        super(0);
        this.e = item;
    }

    public final com.adguard.android.management.filtering.b$c a() {
        com.adguard.android.management.filtering.b item = this.e;
        android.content.Context context = com.adguard.android.management.filtering.b.s6(item);
        com.adguard.android.management.filtering.b item2 = this.e;
        F5.f item3 = com.adguard.android.management.filtering.b.T9(item2);
        com.adguard.android.management.filtering.b item4 = this.e;
        m3.e item5 = com.adguard.android.management.filtering.b.S2(item4);
        return new com.adguard.android.management.filtering.b$c(context, item3, item5);
    }

    public Object invoke() {
        com.adguard.android.management.filtering.b$c item = this.a();
        return item;
    }
}
