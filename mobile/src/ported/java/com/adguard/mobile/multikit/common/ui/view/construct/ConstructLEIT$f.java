package com.adguard.mobile.multikit.common.ui.view.construct;

/** ConstructLEIT.kt */
public final class ConstructLEIT$f extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT e;

    public ConstructLEIT$f(com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT constructLEIT) {
        super(1);
        this.e = constructLEIT;
    }

    public final void a(android.text.TextWatcher it) {
        kotlin.jvm.internal.p.g((Object) it, "it");
        com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT constructLEIT = this.e;
        v5.d item = com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT.r(constructLEIT);
        if (item == null) {
            return;
        }
        item.k(it);
    }

    public Object invoke(Object object) {
        android.text.TextWatcher textWatcher = (android.text.TextWatcher) object;
        this.a(textWatcher);
        e7.E item = e7.E.a;
        return item;
    }
}
