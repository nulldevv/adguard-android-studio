package com.adguard.android.service;

/** SamsungPayService.kt */
public final class SamsungPayService$a$a extends kotlin.jvm.internal.n implements kotlin.jvm.functions.Function1 {
    public SamsungPayService$a$a(Object object) {
        super(1, object, com.adguard.android.service.SamsungPayService$a.class, "onProtectionStateChanged", "onProtectionStateChanged(Lcom/adguard/android/management/protection/StateInfo;)V", 0);
    }

    public final void b(T0.i p0) {
        kotlin.jvm.internal.p.g((Object) p0, "p0");
        Object object = this.receiver;
        com.adguard.android.service.SamsungPayService$a item = (com.adguard.android.service.SamsungPayService$a) object;
        com.adguard.android.service.SamsungPayService$a.b(item, p0);
    }

    public Object invoke(Object object) {
        T0.i item = (T0.i) object;
        this.b(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
