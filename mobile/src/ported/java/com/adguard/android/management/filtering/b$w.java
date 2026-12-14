package com.adguard.android.management.filtering;

/** FilteringManagerImpl.kt */
public final class b$w extends kotlin.jvm.internal.r implements t7.a {
    public final com.adguard.android.management.filtering.b e;
    public final int i;

    public b$w(com.adguard.android.management.filtering.b item, int value) {
        super(0);
        this.e = item;
        this.i = value;
    }

    public Object invoke() {
        this.invokeTyped();
        e7.E item = e7.E.a;
        return item;
    }

    public final void invokeTyped() {
        kotlin.jvm.internal.G item = new kotlin.jvm.internal.G();
        com.adguard.android.management.filtering.b item2 = this.e;
        F.b item3 = com.adguard.android.management.filtering.b.wb(item2);
        com.adguard.android.management.filtering.b item4 = this.e;
        int value = this.i;
        com.adguard.android.management.filtering.b$w$a item5 = new com.adguard.android.management.filtering.b$w$a(item4, value, item);
        item3.y((kotlin.jvm.functions.Function1) item5);
        Object object = item.e;
        java.util.List list = (java.util.List) object;
        if (list == null) {
            com.adguard.android.management.filtering.b item6 = this.e;
            F.b item7 = com.adguard.android.management.filtering.b.wb(item6);
            item7.w();
            return;
        }
        com.adguard.android.management.filtering.b item8 = this.e;
        F.b item9 = com.adguard.android.management.filtering.b.wb(item8);
        F.b$e item10 = F.b$e.TrafficFiltering;
        item9.i(list, item10);
        com.adguard.android.management.filtering.b item11 = this.e;
        F.b item12 = com.adguard.android.management.filtering.b.wb(item11);
        item12.w();
    }
}
