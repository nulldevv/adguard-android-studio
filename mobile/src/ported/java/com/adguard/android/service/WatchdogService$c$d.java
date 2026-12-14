package com.adguard.android.service;

/** WatchdogService.kt */
public final class WatchdogService$c$d extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public static final com.adguard.android.service.WatchdogService$c$d e;

    static {
        com.adguard.android.service.WatchdogService$c$d item = new com.adguard.android.service.WatchdogService$c$d();
        e = item;
    }

    public WatchdogService$c$d() {
        super(1);
    }

    public final void a(C3.n item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$null");
        item.info("App is alive, but should not be restored");
    }

    public Object invoke(Object object) {
        C3.n item = (C3.n) object;
        this.a(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
