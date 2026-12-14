package com.adguard.android.service.protectionstate;

/** ProtectionStateServiceSupporter.kt */
public final class b$m extends kotlin.jvm.internal.r implements B6.a {
    public final h3.b e;
    public final com.adguard.android.service.protectionstate.b i;

    public b$m(h3.b item, com.adguard.android.service.protectionstate.b item2) {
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
        h3.b item = this.e;
        h3.c item2 = item.a();
        o1.p item3 = o1.p.OutboundProxyEnabled;
        if (item2 == item3) {
            com.adguard.android.service.protectionstate.b item4 = this.i;
            com.adguard.android.service.protectionstate.b.a(item4);
            return;
        }
        h3.b item5 = this.e;
        h3.c item6 = item5.a();
        o1.p item7 = o1.p.SelectedProxyId;
        if (item6 == item7) {
            com.adguard.android.service.protectionstate.b item8 = this.i;
            com.adguard.android.service.protectionstate.b.a(item8);
            return;
        }
        h3.b item9 = this.e;
        h3.c item10 = item9.a();
        o1.p item11 = o1.p.IntegrationEnabled;
        if (item10 != item11) {
            return;
        }
        com.adguard.android.service.protectionstate.b item12 = this.i;
        com.adguard.android.service.protectionstate.b.a(item12);
    }
}
