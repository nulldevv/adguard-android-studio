package com.adguard.android.management.filtering;

/** FilteringManagerImpl.kt */
public final class b$z extends kotlin.jvm.internal.r implements t7.a {
    public final com.adguard.android.management.filtering.b e;
    public final java.util.List i;
    public final boolean j;

    public b$z(com.adguard.android.management.filtering.b item, java.util.List list, boolean flag) {
        super(0);
        this.e = item;
        this.i = list;
        this.j = flag;
    }

    public Object invoke() {
        this.invokeTyped();
        e7.E item = e7.E.a;
        return item;
    }

    public final void invokeTyped() {
        com.adguard.android.management.filtering.b item = this.e;
        F.b item2 = com.adguard.android.management.filtering.b.wb(item);
        com.adguard.android.management.filtering.b item3 = this.e;
        java.util.List list = this.i;
        boolean flag = this.j;
        com.adguard.android.management.filtering.b$z$a item4 = new com.adguard.android.management.filtering.b$z$a(item3, list, flag);
        item2.y((kotlin.jvm.functions.Function1) item4);
        com.adguard.android.management.filtering.b item5 = this.e;
        F.b item6 = com.adguard.android.management.filtering.b.wb(item5);
        item6.w();
    }
}
