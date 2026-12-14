package com.adguard.android.service;

/** StartOnBootService.kt */
public final class StartOnBootService$d extends kotlin.jvm.internal.r implements t7.a {
    public final com.adguard.android.service.StartOnBootService e;

    public StartOnBootService$d(com.adguard.android.service.StartOnBootService startOnBootService) {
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
        if (!flag) {
            com.adguard.android.service.StartOnBootService startOnBootService2 = this.e;
            G0.c item = com.adguard.android.service.StartOnBootService.b(startOnBootService2);
            G0.a item2 = G0.a.Protection;
            G0.c$d item3 = G0.c$d.b;
            com.adguard.android.service.StartOnBootService startOnBootService3 = this.e;
            kotlin.jvm.functions.Function2 function2 = com.adguard.android.service.StartOnBootService.e(startOnBootService3);
            androidx.core.app.NotificationCompat$Builder builder = S4.f$a.a((S4.f) item, (S4.c) item2, (S4.e) item3, function2, (kotlin.jvm.functions.Function2) null, 8, (Object) null);
            k3.a item4 = k3.a.a;
            boolean flag2 = item4.j();
            if (!flag2) {
                com.adguard.android.service.StartOnBootService startOnBootService4 = this.e;
                int value = ((S4.e) item3).a();
                android.app.Notification notification = builder.build();
                kotlin.jvm.internal.p.f((Object) notification, "build(...)");
                com.adguard.mobile.multikit.common.ui.extension.m.a((android.app.Service) startOnBootService4, value, notification, 1);
                com.adguard.android.service.StartOnBootService startOnBootService5 = this.e;
                m3.e item5 = com.adguard.android.service.StartOnBootService.a(startOnBootService5);
                com.adguard.android.service.StartOnBootService$b item6 = com.adguard.android.service.StartOnBootService$b.Started;
                Class type = com.adguard.android.service.StartOnBootService$b.class;
                kotlin.reflect.KClass kClass = kotlin.jvm.internal.H.b(type);
                item5.a((Object) kClass, (Object) item6);
                com.adguard.android.service.StartOnBootService startOnBootService6 = this.e;
                com.adguard.android.service.StartOnBootService.f(startOnBootService6, true);
                return;
            }
            com.adguard.android.service.StartOnBootService startOnBootService7 = this.e;
            int value2 = ((S4.e) item3).a();
            android.app.Notification notification2 = builder.build();
            kotlin.jvm.internal.p.f((Object) notification2, "build(...)");
            com.adguard.mobile.multikit.common.ui.extension.m.a((android.app.Service) startOnBootService7, value2, notification2, 0x40000000);
            com.adguard.android.service.StartOnBootService startOnBootService8 = this.e;
            m3.e item7 = com.adguard.android.service.StartOnBootService.a(startOnBootService8);
            com.adguard.android.service.StartOnBootService$b item8 = com.adguard.android.service.StartOnBootService$b.Started;
            Class type2 = com.adguard.android.service.StartOnBootService$b.class;
            kotlin.reflect.KClass kClass2 = kotlin.jvm.internal.H.b(type2);
            item7.a((Object) kClass2, (Object) item8);
            com.adguard.android.service.StartOnBootService startOnBootService9 = this.e;
            com.adguard.android.service.StartOnBootService.f(startOnBootService9, true);
            return;
        }
        com.adguard.android.service.StartOnBootService$a item9 = com.adguard.android.service.StartOnBootService.m;
        C3.a item10 = com.adguard.android.service.StartOnBootService$a.n(item9);
        item10.info("Service is already started, do nothing");
    }
}
