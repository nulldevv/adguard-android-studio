package com.adguard.android.service;

/** StartOnBootService.kt */
public final class StartOnBootService$d extends kotlin.jvm.internal.r implements B6.a {
    public final com.adguard.android.service.StartOnBootService e;

    public StartOnBootService$d(com.adguard.android.service.StartOnBootService startOnBootService) {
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
        if (!flag) {
            com.adguard.android.service.StartOnBootService startOnBootService2 = this.e;
            B0.c item = com.adguard.android.service.StartOnBootService.b(startOnBootService2);
            B0.a item2 = B0.a.Protection;
            B0.c$d item3 = B0.c$d.b;
            com.adguard.android.service.StartOnBootService startOnBootService3 = this.e;
            kotlin.jvm.functions.Function2 function2 = com.adguard.android.service.StartOnBootService.e(startOnBootService3);
            androidx.core.app.NotificationCompat$Builder builder = P3.f$a.a((P3.f) item, (P3.c) item2, (P3.e) item3, function2, (kotlin.jvm.functions.Function2) null, 8, (Object) null);
            n2.a item4 = n2.a.a;
            boolean flag2 = item4.j();
            if (!flag2) {
                com.adguard.android.service.StartOnBootService startOnBootService4 = this.e;
                int value = ((P3.e) item3).a();
                android.app.Notification notification = builder.build();
                kotlin.jvm.internal.p.e((Object) notification, "build(...)");
                com.adguard.mobile.multikit.common.ui.extension.h.a((android.app.Service) startOnBootService4, value, notification, 1);
                com.adguard.android.service.StartOnBootService startOnBootService5 = this.e;
                p2.e item5 = com.adguard.android.service.StartOnBootService.a(startOnBootService5);
                com.adguard.android.service.StartOnBootService$b item6 = com.adguard.android.service.StartOnBootService$b.Started;
                Class type = com.adguard.android.service.StartOnBootService$b.class;
                kotlin.reflect.KClass kClass = kotlin.jvm.internal.G.b(type);
                item5.b((Object) kClass, (Object) item6);
                com.adguard.android.service.StartOnBootService startOnBootService6 = this.e;
                com.adguard.android.service.StartOnBootService.f(startOnBootService6, true);
                return;
            }
            com.adguard.android.service.StartOnBootService startOnBootService7 = this.e;
            int value2 = ((P3.e) item3).a();
            android.app.Notification notification2 = builder.build();
            kotlin.jvm.internal.p.e((Object) notification2, "build(...)");
            com.adguard.mobile.multikit.common.ui.extension.h.a((android.app.Service) startOnBootService7, value2, notification2, 0x40000000);
            com.adguard.android.service.StartOnBootService startOnBootService8 = this.e;
            p2.e item7 = com.adguard.android.service.StartOnBootService.a(startOnBootService8);
            com.adguard.android.service.StartOnBootService$b item8 = com.adguard.android.service.StartOnBootService$b.Started;
            Class type2 = com.adguard.android.service.StartOnBootService$b.class;
            kotlin.reflect.KClass kClass2 = kotlin.jvm.internal.G.b(type2);
            item7.b((Object) kClass2, (Object) item8);
            com.adguard.android.service.StartOnBootService startOnBootService9 = this.e;
            com.adguard.android.service.StartOnBootService.f(startOnBootService9, true);
            return;
        }
        com.adguard.android.service.StartOnBootService$a item9 = com.adguard.android.service.StartOnBootService.m;
        F2.a item10 = com.adguard.android.service.StartOnBootService$a.n(item9);
        item10.info("Service is already started, do nothing");
    }
}
