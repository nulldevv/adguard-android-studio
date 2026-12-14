package com.adguard.mobile.multikit.common.ui.view.construct;

/** ConstructLEIT.kt */
public final class ConstructLEIT$h extends kotlin.jvm.internal.r implements t7.a {
    public final com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT e;

    public ConstructLEIT$h(com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT constructLEIT) {
        super(0);
        this.e = constructLEIT;
    }

    public final Boolean invokeTyped() {
        com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT constructLEIT = this.e;
        boolean flag = ((android.view.View) constructLEIT).isEnabled();
        return Boolean.valueOf(flag);
    }

    public Object invoke() {
        Boolean item = this.invokeTyped();
        return item;
    }
}
