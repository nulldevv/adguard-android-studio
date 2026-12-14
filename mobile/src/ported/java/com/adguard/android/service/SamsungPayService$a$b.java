package com.adguard.android.service;

/** SamsungPayService.kt */
public final class SamsungPayService$a$b extends kotlin.jvm.internal.n implements kotlin.jvm.functions.Function1 {
    public SamsungPayService$a$b(Object object) {
        super(1, object, com.adguard.android.service.SamsungPayService$a.class, "onCloseSystemDialogsEvent", "onCloseSystemDialogsEvent(Lcom/adguard/android/receiver/CloseSystemDialogsReceiver$CloseSystemDialogsEvent;)V", 0);
    }

    public final void b(u1.a$b p0) {
        kotlin.jvm.internal.p.g((Object) p0, "p0");
        Object object = this.receiver;
        com.adguard.android.service.SamsungPayService$a item = (com.adguard.android.service.SamsungPayService$a) object;
        com.adguard.android.service.SamsungPayService$a.a(item, p0);
    }

    public Object invoke(Object object) {
        u1.a$b item = (u1.a$b) object;
        this.b(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
