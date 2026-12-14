package com.adguard.android.service;

/** StartOnBootService.kt */
public final class StartOnBootService$e extends kotlin.jvm.internal.r implements t7.a {
    public final com.adguard.android.service.StartOnBootService e;

    public StartOnBootService$e(com.adguard.android.service.StartOnBootService startOnBootService) {
        super(0);
        this.e = startOnBootService;
    }

    public Object invoke() {
        this.invokeTyped();
        e7.E item = e7.E.a;
        return item;
    }

    public final void invokeTyped() {
        com.adguard.android.service.StartOnBootService startOnBootService = this.e;
        boolean flag = com.adguard.android.service.StartOnBootService.c(startOnBootService);
        if (flag) {
            com.adguard.android.service.StartOnBootService startOnBootService2 = this.e;
            ((android.app.Service) startOnBootService2).stopForeground(false);
            com.adguard.android.service.StartOnBootService startOnBootService3 = this.e;
            G0.c item = com.adguard.android.service.StartOnBootService.b(startOnBootService3);
            G0.c$d item2 = G0.c$d.b;
            ((S4.b) item).k((S4.e) item2);
            com.adguard.android.service.StartOnBootService startOnBootService4 = this.e;
            ((android.app.Service) startOnBootService4).stopSelf();
            com.adguard.android.service.StartOnBootService startOnBootService5 = this.e;
            m3.e item3 = com.adguard.android.service.StartOnBootService.a(startOnBootService5);
            com.adguard.android.service.StartOnBootService$b item4 = com.adguard.android.service.StartOnBootService$b.Stopped;
            Class type = com.adguard.android.service.StartOnBootService$b.class;
            kotlin.reflect.KClass kClass = kotlin.jvm.internal.H.b(type);
            item3.a((Object) kClass, (Object) item4);
            com.adguard.android.service.StartOnBootService startOnBootService6 = this.e;
            com.adguard.android.service.StartOnBootService.f(startOnBootService6, false);
            return;
        }
        com.adguard.android.service.StartOnBootService$a item5 = com.adguard.android.service.StartOnBootService.m;
        C3.a item6 = com.adguard.android.service.StartOnBootService$a.n(item5);
        item6.info("Service has not been started, do nothing");
    }
}
