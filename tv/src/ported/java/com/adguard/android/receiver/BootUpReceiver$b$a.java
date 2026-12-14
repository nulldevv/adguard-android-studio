package com.adguard.android.receiver;

/** BootUpReceiver.kt */
public final class BootUpReceiver$b$a extends kotlin.jvm.internal.r implements B6.a {
    public static final com.adguard.android.receiver.BootUpReceiver$b$a e;

    static {
        com.adguard.android.receiver.BootUpReceiver$b$a item = new com.adguard.android.receiver.BootUpReceiver$b$a();
        e = item;
    }

    public BootUpReceiver$b$a() {
        super(0);
    }

    public Object invoke() {
        this.invokeTyped();
        m6.E item = m6.E.a;
        return item;
    }

    public final void invokeTyped() {
        F2.n item = com.adguard.android.receiver.BootUpReceiver.b();
        item.info("Failed to start foreground service");
    }
}
