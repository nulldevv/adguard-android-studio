package com.adguard.mobile.multikit.common.ui.view.construct;

/** ConstructITDS.kt */
public final class ConstructITDS$e extends kotlin.jvm.internal.r implements t7.a {
    public final com.adguard.mobile.multikit.common.ui.view.construct.ConstructITDS e;

    public ConstructITDS$e(com.adguard.mobile.multikit.common.ui.view.construct.ConstructITDS constructITDS) {
        super(0);
        this.e = constructITDS;
    }

    public final Boolean invokeTyped() {
        com.adguard.mobile.multikit.common.ui.view.construct.ConstructITDS constructITDS = this.e;
        boolean flag = ((android.view.View) constructITDS).isEnabled();
        return Boolean.valueOf(flag);
    }

    public Object invoke() {
        Boolean item = this.invokeTyped();
        return item;
    }
}
