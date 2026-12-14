package com.adguard.android.receiver;

/** BootUpReceiver.kt */
public final class BootUpReceiver$b$b extends kotlin.jvm.internal.r implements B6.a {
    public static final com.adguard.android.receiver.BootUpReceiver$b$b e;

    static {
        com.adguard.android.receiver.BootUpReceiver$b$b item = new com.adguard.android.receiver.BootUpReceiver$b$b();
        e = item;
    }

    public BootUpReceiver$b$b() {
        super(0);
    }

    public Object invoke() {
        this.invokeTyped();
        m6.E item = m6.E.a;
        return item;
    }

    public final void invokeTyped() {
        F2.n item = com.adguard.android.receiver.BootUpReceiver.b();
        item.info("Last protection state is disabled, do nothing");
    }
}
