package com.adguard.android.service;

/** StartOnBootService.kt */
public final class StartOnBootService$f extends kotlin.jvm.internal.r implements t7.a {
    public final com.adguard.android.service.StartOnBootService e;

    public StartOnBootService$f(com.adguard.android.service.StartOnBootService startOnBootService) {
        super(0);
        this.e = startOnBootService;
    }

    public final m3.L a() {
        com.adguard.android.service.StartOnBootService startOnBootService = this.e;
        m3.N item = com.adguard.android.service.StartOnBootService.d(startOnBootService);
        return item.b("start_on_boot_service");
    }

    public Object invoke() {
        m3.L item = this.a();
        return item;
    }
}
