package com.adguard.android.service;

/** StartOnBootService.kt */
public final class StartOnBootService$f extends kotlin.jvm.internal.r implements B6.a {
    public final com.adguard.android.service.StartOnBootService e;

    public StartOnBootService$f(com.adguard.android.service.StartOnBootService startOnBootService) {
        super(0);
        this.e = startOnBootService;
    }

    public final p2.K a() {
        com.adguard.android.service.StartOnBootService startOnBootService = this.e;
        p2.M item = com.adguard.android.service.StartOnBootService.d(startOnBootService);
        return item.b("start_on_boot_service");
    }

    public Object invoke() {
        p2.K item = this.a();
        return item;
    }
}
