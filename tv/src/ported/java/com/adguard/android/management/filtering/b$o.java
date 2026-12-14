package com.adguard.android.management.filtering;

/** FilteringManagerImpl.kt */
public final class b$o extends kotlin.jvm.internal.r implements B6.a {
    public final com.adguard.android.management.filtering.b e;
    public final int i;
    public final boolean j;

    public b$o(com.adguard.android.management.filtering.b item, int value, boolean flag) {
        super(0);
        this.e = item;
        this.i = value;
        this.j = flag;
    }

    public Object invoke() {
        this.invokeTyped();
        m6.E item = m6.E.a;
        return item;
    }

    public final void invokeTyped() {
        com.adguard.android.management.filtering.b item = this.e;
        D.b item2 = com.adguard.android.management.filtering.b.e2(item);
        com.adguard.android.management.filtering.b item3 = this.e;
        int value = this.i;
        boolean flag = this.j;
        com.adguard.android.management.filtering.b$o$a item4 = new com.adguard.android.management.filtering.b$o$a(item3, value, flag);
        item2.u((kotlin.jvm.functions.Function1) item4);
        com.adguard.android.management.filtering.b item5 = this.e;
        D.b item6 = com.adguard.android.management.filtering.b.e2(item5);
        item6.s();
    }
}
