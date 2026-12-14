package com.adguard.android.management.filtering;

/** FilteringManagerImpl.kt */
public final class b$j extends kotlin.jvm.internal.r implements t7.a {
    public final V.c e;
    public final com.adguard.android.management.filtering.b i;

    public b$j(V.c item, com.adguard.android.management.filtering.b item2) {
        super(0);
        this.e = item;
        this.i = item2;
    }

    public Object invoke() {
        this.invokeTyped();
        e7.E item = e7.E.a;
        return item;
    }

    public final void invokeTyped() {
        V.c item = this.e;
        java.util.Map map = item.Q();
        com.adguard.android.management.filtering.b item2 = this.i;
        if (map == null) {
            V.c item3 = this.e;
            java.util.Map map2 = item3.i();
            com.adguard.android.management.filtering.b item4 = this.i;
            if (map2 == null) {
                return;
            }
            com.adguard.android.management.filtering.b$e item5 = com.adguard.android.management.filtering.b$e.Overwrite;
            com.adguard.android.management.filtering.b$j$b item6 = com.adguard.android.management.filtering.b$j$b.e;
            com.adguard.android.management.filtering.b.e2(item4, map2, item5, (kotlin.jvm.functions.Function2) item6);
            return;
        }
        com.adguard.android.management.filtering.b$e item7 = com.adguard.android.management.filtering.b$e.Overwrite;
        com.adguard.android.management.filtering.b$j$a item8 = com.adguard.android.management.filtering.b$j$a.e;
        com.adguard.android.management.filtering.b.e2(item2, map, item7, (kotlin.jvm.functions.Function2) item8);
        V.c item9 = this.e;
        java.util.Map map3 = item9.i();
        com.adguard.android.management.filtering.b item10 = this.i;
        if (map3 == null) {
            return;
        }
        com.adguard.android.management.filtering.b$e item11 = com.adguard.android.management.filtering.b$e.Overwrite;
        com.adguard.android.management.filtering.b$j$b item12 = com.adguard.android.management.filtering.b$j$b.e;
        com.adguard.android.management.filtering.b.e2(item10, map3, item11, (kotlin.jvm.functions.Function2) item12);
    }
}
