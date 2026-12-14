package com.adguard.mobile.multikit.common.ui.view.construct;

/** ConstructLEIT.kt */
public final class ConstructLEIT$b extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT e;

    public ConstructLEIT$b(com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT constructLEIT) {
        super(1);
        this.e = constructLEIT;
    }

    public final void a(com.adguard.mobile.multikit.common.ui.view.ConstructEditText it) {
        kotlin.jvm.internal.p.f((Object) it, "it");
        k4.b item = new k4.b();
        com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT constructLEIT = this.e;
        p4.m item2 = com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT.l(constructLEIT);
        item.a(item2, it);
    }

    public Object invoke(Object object) {
        com.adguard.mobile.multikit.common.ui.view.ConstructEditText constructEditText = (com.adguard.mobile.multikit.common.ui.view.ConstructEditText) object;
        this.a(constructEditText);
        m6.E item = m6.E.a;
        return item;
    }
}
