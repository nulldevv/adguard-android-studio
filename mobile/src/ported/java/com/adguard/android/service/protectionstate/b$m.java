package com.adguard.android.service.protectionstate;

/** ProtectionStateServiceSupporter.kt */
public final class b$m extends kotlin.jvm.internal.r implements t7.a {
    public final e4.b e;
    public final com.adguard.android.service.protectionstate.b i;

    public b$m(e4.b item, com.adguard.android.service.protectionstate.b item2) {
        super(0);
        this.e = item;
        this.i = item2;
    }

    public Object invoke() {
        this.invokeTyped();
        e7.E item = e7.E.a;
        return item;
    }

    public final void invokeTyped() {
        e4.b item = this.e;
        e4.c item2 = item.a();
        z1.p item3 = z1.p.OutboundProxyEnabled;
        if (item2 == item3) {
            com.adguard.android.service.protectionstate.b item4 = this.i;
            com.adguard.android.service.protectionstate.b.a(item4);
            return;
        }
        e4.b item5 = this.e;
        e4.c item6 = item5.a();
        z1.p item7 = z1.p.SelectedProxyId;
        if (item6 == item7) {
            com.adguard.android.service.protectionstate.b item8 = this.i;
            com.adguard.android.service.protectionstate.b.a(item8);
            return;
        }
        e4.b item9 = this.e;
        e4.c item10 = item9.a();
        z1.p item11 = z1.p.IntegrationEnabled;
        if (item10 != item11) {
            return;
        }
        com.adguard.android.service.protectionstate.b item12 = this.i;
        com.adguard.android.service.protectionstate.b.a(item12);
    }
}
