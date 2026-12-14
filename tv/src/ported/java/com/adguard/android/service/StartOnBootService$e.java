package com.adguard.android.service;

/** StartOnBootService.kt */
public final class StartOnBootService$e extends kotlin.jvm.internal.r implements B6.a {
    public final com.adguard.android.service.StartOnBootService e;

    public StartOnBootService$e(com.adguard.android.service.StartOnBootService startOnBootService) {
        super(0);
        this.e = startOnBootService;
    }

    public Object invoke() {
        this.invokeTyped();
        m6.E item = m6.E.a;
        return item;
    }

    public final void invokeTyped() {
        com.adguard.android.service.StartOnBootService startOnBootService = this.e;
        boolean flag = com.adguard.android.service.StartOnBootService.c(startOnBootService);
        if (flag) {
            com.adguard.android.service.StartOnBootService startOnBootService2 = this.e;
            ((android.app.Service) startOnBootService2).stopForeground(false);
            com.adguard.android.service.StartOnBootService startOnBootService3 = this.e;
            B0.c item = com.adguard.android.service.StartOnBootService.b(startOnBootService3);
            B0.c$d item2 = B0.c$d.b;
            ((P3.b) item).k((P3.e) item2);
            com.adguard.android.service.StartOnBootService startOnBootService4 = this.e;
            ((android.app.Service) startOnBootService4).stopSelf();
            com.adguard.android.service.StartOnBootService startOnBootService5 = this.e;
            p2.e item3 = com.adguard.android.service.StartOnBootService.a(startOnBootService5);
            com.adguard.android.service.StartOnBootService$b item4 = com.adguard.android.service.StartOnBootService$b.Stopped;
            Class type = com.adguard.android.service.StartOnBootService$b.class;
            kotlin.reflect.KClass kClass = kotlin.jvm.internal.G.b(type);
            item3.b((Object) kClass, (Object) item4);
            com.adguard.android.service.StartOnBootService startOnBootService6 = this.e;
            com.adguard.android.service.StartOnBootService.f(startOnBootService6, false);
            return;
        }
        com.adguard.android.service.StartOnBootService$a item5 = com.adguard.android.service.StartOnBootService.m;
        F2.a item6 = com.adguard.android.service.StartOnBootService$a.n(item5);
        item6.info("Service has not been started, do nothing");
    }
}
