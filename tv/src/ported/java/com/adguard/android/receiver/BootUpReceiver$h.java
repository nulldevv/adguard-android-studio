package com.adguard.android.receiver;

/** BootUpReceiver.kt */
public final class BootUpReceiver$h extends kotlin.jvm.internal.r implements B6.a {
    public final android.content.Context e;

    public BootUpReceiver$h(android.content.Context context) {
        super(0);
        this.e = context;
    }

    public Object invoke() {
        this.invokeTyped();
        m6.E item = m6.E.a;
        return item;
    }

    public final void invokeTyped() {
        com.adguard.android.service.StartOnBootService$a item = com.adguard.android.service.StartOnBootService.m;
        android.content.Context context = this.e;
        ((g3.a) item).h(context);
    }
}
