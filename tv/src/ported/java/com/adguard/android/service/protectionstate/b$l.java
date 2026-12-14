package com.adguard.android.service.protectionstate;

/** ProtectionStateServiceSupporter.kt */
public final class b$l extends kotlin.jvm.internal.r implements B6.a {
    public final N0.i e;
    public final com.adguard.android.service.protectionstate.b i;

    public b$l(N0.i item, com.adguard.android.service.protectionstate.b item2) {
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
        N0.i item2 = this.e;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Request \'Protection manager state changed\' received, info: ");
        stringBuilder.append((Object) item2);
        String text = stringBuilder.toString();
        item.info(text);
        com.adguard.android.service.protectionstate.b item3 = this.i;
        N0.i item4 = this.e;
        com.adguard.android.service.protectionstate.c item5 = com.adguard.android.service.protectionstate.b.j(item3, item4);
        com.adguard.android.service.protectionstate.b.h(item3, item5);
        com.adguard.android.service.protectionstate.b item6 = this.i;
        com.adguard.android.service.protectionstate.b.a(item6);
    }
}
