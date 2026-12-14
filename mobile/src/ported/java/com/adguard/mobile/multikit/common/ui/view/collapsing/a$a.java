package com.adguard.mobile.multikit.common.ui.view.collapsing;

/** CollapsingViewOrchestrator.kt */
public final class a$a extends kotlin.jvm.internal.r implements t7.a {
    public final com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT e;
    public final com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT i;

    public a$a(com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT constructLEIT, com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT constructLEIT2) {
        super(0);
        this.e = constructLEIT;
        this.i = constructLEIT2;
    }

    public Object invoke() {
        this.invokeTyped();
        e7.E item = e7.E.a;
        return item;
    }

    public final void invokeTyped() {
        com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT constructLEIT = this.e;
        constructLEIT.t();
        com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT constructLEIT2 = this.i;
        if (constructLEIT2 == null) {
            com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT constructLEIT3 = this.e;
            ((android.view.View) constructLEIT3).requestFocus();
            return;
        }
        constructLEIT2.t();
        com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT constructLEIT4 = this.e;
        ((android.view.View) constructLEIT4).requestFocus();
    }
}
