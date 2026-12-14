package com.adguard.android.receiver;

/** BootUpReceiver.kt */
public final class BootUpReceiver$b$c extends kotlin.jvm.internal.r implements B6.a {
    public static final com.adguard.android.receiver.BootUpReceiver$b$c e;

    static {
        com.adguard.android.receiver.BootUpReceiver$b$c item = new com.adguard.android.receiver.BootUpReceiver$b$c();
        e = item;
    }

    public BootUpReceiver$b$c() {
        super(0);
    }

    public Object invoke() {
        this.invokeTyped();
        m6.E item = m6.E.a;
        return item;
    }

    public final void invokeTyped() {
        F2.n item = com.adguard.android.receiver.BootUpReceiver.b();
        item.info("Start on boot is disabled, do nothing");
    }
}
