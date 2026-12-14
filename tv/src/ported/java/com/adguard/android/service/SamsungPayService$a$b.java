package com.adguard.android.service;

/** SamsungPayService.kt */
public final class SamsungPayService$a$b extends kotlin.jvm.internal.n implements kotlin.jvm.functions.Function1 {
    public SamsungPayService$a$b(Object object) {
        super(1, object, com.adguard.android.service.SamsungPayService$a.class, "onCloseSystemDialogsEvent", "onCloseSystemDialogsEvent(Lcom/adguard/android/receiver/CloseSystemDialogsReceiver$CloseSystemDialogsEvent;)V", 0);
    }

    public Object invoke(Object object) {
        l1.a$b item = (l1.a$b) object;
        this.t(item);
        m6.E item2 = m6.E.a;
        return item2;
    }

    public final void t(l1.a$b p0) {
        kotlin.jvm.internal.p.f((Object) p0, "p0");
        Object object = this.receiver;
        com.adguard.android.service.SamsungPayService$a item = (com.adguard.android.service.SamsungPayService$a) object;
        com.adguard.android.service.SamsungPayService$a.a(item, p0);
    }
}
