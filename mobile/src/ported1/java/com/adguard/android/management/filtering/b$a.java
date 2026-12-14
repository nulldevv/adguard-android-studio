package com.adguard.android.management.filtering;

/** FilteringManagerImpl.kt */
public final class b$a extends kotlin.jvm.internal.n implements kotlin.jvm.functions.Function1 {
    public b$a(Object object) {
        super(1, object, com.adguard.android.management.filtering.b.class, "onAppsListChangedEvent", "onAppsListChangedEvent(Lcom/adguard/android/management/AppsProvider$AppsListChangedEvent;)V", 0);
    }

    public final void b(h.d$e p0) {
        kotlin.jvm.internal.p.g((Object) p0, "p0");
        Object object = this.receiver;
        com.adguard.android.management.filtering.b item = (com.adguard.android.management.filtering.b) object;
        com.adguard.android.management.filtering.b.yb(item, p0);
    }

    public Object invoke(Object object) {
        h.d$e item = (h.d$e) object;
        this.b(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
