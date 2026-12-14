package com.adguard.android.management.filtering;

/** FilteringManagerImpl.kt */
public final class b$q extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public static final com.adguard.android.management.filtering.b$q e;

    static {
        com.adguard.android.management.filtering.b$q item = new com.adguard.android.management.filtering.b$q();
        e = item;
    }

    public b$q() {
        super(1);
    }

    public final Comparable a(h1.d it) {
        kotlin.jvm.internal.p.f((Object) it, "it");
        h1.a item = it.a();
        boolean flag = item.h();
        Boolean item2 = Boolean.valueOf(flag);
        return item2;
    }

    public Object invoke(Object object) {
        h1.d item = (h1.d) object;
        Comparable comparable = this.a(item);
        return comparable;
    }
}
