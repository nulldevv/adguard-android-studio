package com.adguard.android.management.filtering;

/** FilteringManagerImpl.kt */
public final class b$A extends kotlin.jvm.internal.r implements t7.a {
    public final com.adguard.android.management.filtering.b e;
    public final int i;
    public final boolean j;

    public b$A(com.adguard.android.management.filtering.b item, int value, boolean flag) {
        super(0);
        this.e = item;
        this.i = value;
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
        int value = this.i;
        boolean flag = this.j;
        com.adguard.android.management.filtering.b$A$a item4 = new com.adguard.android.management.filtering.b$A$a(item3, value, flag);
        item2.y((kotlin.jvm.functions.Function1) item4);
        com.adguard.android.management.filtering.b item5 = this.e;
        F.b item6 = com.adguard.android.management.filtering.b.wb(item5);
        item6.w();
    }
}
