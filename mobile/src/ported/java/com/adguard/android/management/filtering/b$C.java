package com.adguard.android.management.filtering;

/** FilteringManagerImpl.kt */
public final class b$C extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public static final com.adguard.android.management.filtering.b$C e;

    static {
        com.adguard.android.management.filtering.b$C item = new com.adguard.android.management.filtering.b$C();
        e = item;
    }

    public b$C() {
        super(1);
    }

    public final Comparable a(p1.d it) {
        kotlin.jvm.internal.p.g((Object) it, "it");
        p1.a item = it.a();
        boolean flag = item.j();
        Boolean item2 = Boolean.valueOf(flag);
        return item2;
    }

    public Object invoke(Object object) {
        p1.d item = (p1.d) object;
        Comparable comparable = this.a(item);
        return comparable;
    }
}
