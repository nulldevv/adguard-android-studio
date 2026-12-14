package com.adguard.android.management.filtering;

/** FilteringManagerImpl.kt */
public final class b$s extends kotlin.jvm.internal.r implements t7.a {
    public final com.adguard.android.management.filtering.b e;
    public final String i;

    public b$s(com.adguard.android.management.filtering.b item, String text) {
        super(0);
        this.e = item;
        this.i = text;
    }

    public Object invoke() {
        this.invokeTyped();
        e7.E item = e7.E.a;
        return item;
    }

    public final void invokeTyped() {
        com.adguard.android.management.filtering.b$d item = com.adguard.android.management.filtering.b.A5();
        C3.n item2 = item.a();
        item2.info("Request \'provide filter info\' received");
        com.adguard.android.management.filtering.b item3 = this.e;
        String text = this.i;
        D.a item4 = item3.g7(text);
        com.adguard.android.management.filtering.b item5 = this.e;
        m3.e item6 = com.adguard.android.management.filtering.b.S2(item5);
        D.b item7 = new D.b(item4);
        Class type = D.b.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.H.b(type);
        item6.a((Object) kClass, (Object) item7);
    }
}
