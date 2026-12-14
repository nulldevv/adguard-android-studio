package com.adguard.android.service;

/** WatchdogService.kt */
public final class WatchdogService$c$b extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public static final com.adguard.android.service.WatchdogService$c$b e;

    static {
        com.adguard.android.service.WatchdogService$c$b item = new com.adguard.android.service.WatchdogService$c$b();
        e = item;
    }

    public WatchdogService$c$b() {
        super(1);
    }

    public final void a(C3.n item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$null");
        item.info("App is alive, but watchdog is not needed, stop it");
    }

    public Object invoke(Object object) {
        C3.n item = (C3.n) object;
        this.a(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
