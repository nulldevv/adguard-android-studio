package com.adguard.android.management.filtering;

/** FilteringManagerImpl.kt */
public final class b$a extends kotlin.jvm.internal.n implements kotlin.jvm.functions.Function1 {
    public b$a(Object object) {
        super(1, object, com.adguard.android.management.filtering.b.class, "onAppsListChangedEvent", "onAppsListChangedEvent(Lcom/adguard/android/management/AppsProvider$AppsListChangedEvent;)V", 0);
    }

    public Object invoke(Object object) {
        h.d$e item = (h.d$e) object;
        this.t(item);
        m6.E item2 = m6.E.a;
        return item2;
    }

    public final void t(h.d$e p0) {
        kotlin.jvm.internal.p.f((Object) p0, "p0");
        Object object = this.receiver;
        com.adguard.android.management.filtering.b item = (com.adguard.android.management.filtering.b) object;
        com.adguard.android.management.filtering.b.g2(item, p0);
    }
}
