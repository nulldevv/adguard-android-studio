package com.adguard.mobile.multikit.common.ui.view.construct;

/** ConstructITIP.kt */
public final class ConstructITIP$e extends kotlin.jvm.internal.r implements t7.a {
    public final com.adguard.mobile.multikit.common.ui.view.construct.ConstructITIP e;

    public ConstructITIP$e(com.adguard.mobile.multikit.common.ui.view.construct.ConstructITIP constructITIP) {
        super(0);
        this.e = constructITIP;
    }

    public final Boolean invokeTyped() {
        com.adguard.mobile.multikit.common.ui.view.construct.ConstructITIP constructITIP = this.e;
        boolean flag = ((android.view.View) constructITIP).isEnabled();
        return Boolean.valueOf(flag);
    }

    public Object invoke() {
        Boolean item = this.invokeTyped();
        return item;
    }
}
