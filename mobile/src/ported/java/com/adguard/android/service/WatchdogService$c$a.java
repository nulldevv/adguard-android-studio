package com.adguard.android.service;

/** WatchdogService.kt */
public final class WatchdogService$c$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public static final com.adguard.android.service.WatchdogService$c$a e;

    static {
        com.adguard.android.service.WatchdogService$c$a item = new com.adguard.android.service.WatchdogService$c$a();
        e = item;
    }

    public WatchdogService$c$a() {
        super(1);
    }

    public final void a(C3.n item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$null");
        item.debug("App is alive, do nothing");
    }

    public Object invoke(Object object) {
        C3.n item = (C3.n) object;
        this.a(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
