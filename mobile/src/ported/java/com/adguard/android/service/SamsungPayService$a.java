package com.adguard.android.service;

/** SamsungPayService.kt */
public final class SamsungPayService$a {
    public final android.content.Context a;
    public final Z0.a b;
    public final o.a c;

    public SamsungPayService$a(android.content.Context context, Z0.a manager, o.a androidPermissionManager, m3.e item) {
        kotlin.jvm.internal.p.g((Object) context, "context");
        kotlin.jvm.internal.p.g((Object) manager, "manager");
        kotlin.jvm.internal.p.g((Object) androidPermissionManager, "androidPermissionManager");
        kotlin.jvm.internal.p.g((Object) item, "bus");
        this.a = context;
        this.b = manager;
        this.c = androidPermissionManager;
        com.adguard.android.service.SamsungPayService$a$a item2 = new com.adguard.android.service.SamsungPayService$a$a((Object) this);
        Class type = T0.i.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.H.b(type);
        item.b((Object) kClass, false, false, true, (kotlin.jvm.functions.Function1) item2);
        com.adguard.android.service.SamsungPayService$a$b item3 = new com.adguard.android.service.SamsungPayService$a$b((Object) this);
        Class type2 = u1.a$b.class;
        kotlin.reflect.KClass kClass2 = kotlin.jvm.internal.H.b(type2);
        item.b((Object) kClass2, false, false, true, (kotlin.jvm.functions.Function1) item3);
    }

    public static final void a(com.adguard.android.service.SamsungPayService$a item, u1.a$b item2) {
        item.c(item2);
    }

    public static final void b(com.adguard.android.service.SamsungPayService$a item, T0.i item2) {
        item.d(item2);
    }

    public final void c(u1.a$b item) {
        Z0.a item2 = this.b;
        boolean flag = item2.B0();
        if (flag) {
            o.a item3 = this.c;
            boolean flag2 = item3.a();
            if (flag2) {
                com.adguard.android.service.SamsungPayService$b item4 = com.adguard.android.service.SamsungPayService.m;
                android.content.Context context = this.a;
                String text = com.adguard.android.service.SamsungPayService$b.m(item4);
                com.adguard.android.service.SamsungPayService$b.o(item4, context, text, 2000L);
                return;
            }
            com.adguard.android.service.SamsungPayService$b item5 = com.adguard.android.service.SamsungPayService.m;
            C3.a item6 = com.adguard.android.service.SamsungPayService$b.n(item5);
            item6.debug("Should not schedule exact alarms, do nothing");
            return;
        }
        com.adguard.android.service.SamsungPayService$b item7 = com.adguard.android.service.SamsungPayService.m;
        C3.a item8 = com.adguard.android.service.SamsungPayService$b.n(item7);
        item8.debug("Samsung Pay autopause is disabled, do nothing");
    }

    public final void d(T0.i item) {
        T0.i$d item2 = item.f();
        int[] array = com.adguard.android.service.SamsungPayService$a$c.a;
        int value = ((Enum) item2).ordinal();
        int value2 = array[value];
        if (value2 == 1) {
            com.adguard.android.service.SamsungPayService$b item3 = com.adguard.android.service.SamsungPayService.m;
            C3.a item4 = com.adguard.android.service.SamsungPayService$b.n(item3);
            item4.info("Protection is started, cancelling Samsung Pay alarms and stopping the service");
            android.content.Context context = this.a;
            com.adguard.android.service.SamsungPayService$b.l(item3, context);
            android.content.Context context2 = this.a;
            ((d4.a) item3).k(context2);
            return;
        }
    }
}
