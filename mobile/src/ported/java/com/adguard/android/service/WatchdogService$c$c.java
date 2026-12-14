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

    public final void a(C3.n item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$null");
        item.info("App is dead, restore protection");
    }

    public Object invoke(Object object) {
        C3.n item = (C3.n) object;
        this.a(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
