package com.adguard.android.service;

/** WatchdogService.kt */
public final class WatchdogService$c$c extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public static final com.adguard.android.service.WatchdogService$c$c e;

    static {
        com.adguard.android.service.WatchdogService$c$c item = new com.adguard.android.service.WatchdogService$c$c();
        e = item;
    }

    public WatchdogService$c$c() {
        super(1);
    }

    public final void a(F2.n item) {
        kotlin.jvm.internal.p.f((Object) item, "$this$null");
        item.info("App is dead, restore protection");
    }

    public Object invoke(Object object) {
        F2.n item = (F2.n) object;
        this.a(item);
        m6.E item2 = m6.E.a;
        return item2;
    }
}
