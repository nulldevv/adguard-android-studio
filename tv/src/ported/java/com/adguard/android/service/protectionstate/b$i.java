package com.adguard.android.service.protectionstate;

/** ProtectionStateServiceSupporter.kt */
public final class b$i extends kotlin.jvm.internal.r implements B6.a {
    public final com.adguard.android.service.protectionstate.b e;
    public final a1.a$a i;

    public b$i(com.adguard.android.service.protectionstate.b item, a1.a$a item2) {
        super(0);
        this.e = item;
        this.i = item2;
    }

    public Object invoke() {
        this.invokeTyped();
        m6.E item = m6.E.a;
        return item;
    }

    public final void invokeTyped() {
        F2.n item = com.adguard.android.service.protectionstate.b.b();
        item.info("Request \'Current protection session data changed\' received");
        com.adguard.android.service.protectionstate.b item2 = this.e;
        a1.a$a item3 = this.i;
        com.adguard.android.service.protectionstate.b.i(item2, item3);
        com.adguard.android.service.protectionstate.b item4 = this.e;
        com.adguard.android.service.protectionstate.b.a(item4);
    }
}
