package com.adguard.mobile.multikit.common.ui.view.construct;

/** ConstructITT.kt */
public final class ConstructITT$d extends kotlin.jvm.internal.r implements B6.a {
    public final com.adguard.mobile.multikit.common.ui.view.construct.ConstructITT e;

    public ConstructITT$d(com.adguard.mobile.multikit.common.ui.view.construct.ConstructITT constructITT) {
        super(0);
        this.e = constructITT;
    }

    public final Boolean invokeTyped() {
        com.adguard.mobile.multikit.common.ui.view.construct.ConstructITT constructITT = this.e;
        boolean flag = ((android.view.View) constructITT).isEnabled();
        return Boolean.valueOf(flag);
    }

    public Object invoke() {
        Boolean item = this.invokeTyped();
        return item;
    }
}
