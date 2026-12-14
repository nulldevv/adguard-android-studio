package com.adguard.android.management.filtering;

/** FilteringManagerImpl.kt */
public final class b$D extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public static final com.adguard.android.management.filtering.b$D e;

    static {
        com.adguard.android.management.filtering.b$D item = new com.adguard.android.management.filtering.b$D();
        e = item;
    }

    public b$D() {
        super(1);
    }

    public final Comparable a(p1.d it) {
        kotlin.jvm.internal.p.g((Object) it, "it");
        p1.a item = it.a();
        boolean flag = item.i();
        Boolean item2 = Boolean.valueOf(flag);
        return item2;
    }

    public Object invoke(Object object) {
        p1.d item = (p1.d) object;
        Comparable comparable = this.a(item);
        return comparable;
    }
}
