package com.adguard.android.management.filtering;

/** FilteringManagerImpl.kt */
public final class b$g extends kotlin.jvm.internal.r implements B6.a {
    public final com.adguard.android.management.filtering.b e;

    public b$g(com.adguard.android.management.filtering.b item) {
        super(0);
        this.e = item;
    }

    public final com.adguard.android.management.filtering.b$c a() {
        com.adguard.android.management.filtering.b item = this.e;
        android.content.Context context = com.adguard.android.management.filtering.b.Y1(item);
        com.adguard.android.management.filtering.b item2 = this.e;
        B4.f item3 = com.adguard.android.management.filtering.b.c2(item2);
        com.adguard.android.management.filtering.b item4 = this.e;
        p2.e item5 = com.adguard.android.management.filtering.b.W1(item4);
        return new com.adguard.android.management.filtering.b$c(context, item3, item5);
    }

    public Object invoke() {
        com.adguard.android.management.filtering.b$c item = this.a();
        return item;
    }
}
