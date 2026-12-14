package com.adguard.android.management.filtering;

/** FilteringManagerImpl.kt */
public final class b$r extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public static final com.adguard.android.management.filtering.b$r e;

    static {
        com.adguard.android.management.filtering.b$r item = new com.adguard.android.management.filtering.b$r();
        e = item;
    }

    public b$r() {
        super(1);
    }

    public final Comparable a(h1.d it) {
        kotlin.jvm.internal.p.f((Object) it, "it");
        h1.a item = it.a();
        int value = item.b();
        Integer integer = Integer.valueOf(value);
        return integer;
    }

    public Object invoke(Object object) {
        h1.d item = (h1.d) object;
        Comparable comparable = this.a(item);
        return comparable;
    }
}
