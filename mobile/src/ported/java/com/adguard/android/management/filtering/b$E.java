package com.adguard.android.management.filtering;

/** FilteringManagerImpl.kt */
public final class b$E extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public static final com.adguard.android.management.filtering.b$E e;

    static {
        com.adguard.android.management.filtering.b$E item = new com.adguard.android.management.filtering.b$E();
        e = item;
    }

    public b$E() {
        super(1);
    }

    public final Comparable a(p1.d it) {
        kotlin.jvm.internal.p.g((Object) it, "it");
        p1.a item = it.a();
        int value = item.b();
        Integer integer = Integer.valueOf(value);
        return integer;
    }

    public Object invoke(Object object) {
        p1.d item = (p1.d) object;
        Comparable comparable = this.a(item);
        return comparable;
    }
}
