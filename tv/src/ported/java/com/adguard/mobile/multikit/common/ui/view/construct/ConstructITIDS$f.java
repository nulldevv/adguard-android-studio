package com.adguard.mobile.multikit.common.ui.view.construct;

/** ConstructITIDS.kt */
public final class ConstructITIDS$f extends kotlin.jvm.internal.r implements B6.a {
    public final com.adguard.mobile.multikit.common.ui.view.construct.ConstructITIDS e;

    public ConstructITIDS$f(com.adguard.mobile.multikit.common.ui.view.construct.ConstructITIDS constructITIDS) {
        super(0);
        this.e = constructITIDS;
    }

    public final Boolean invokeTyped() {
        com.adguard.mobile.multikit.common.ui.view.construct.ConstructITIDS constructITIDS = this.e;
        boolean flag = ((android.view.View) constructITIDS).isEnabled();
        return Boolean.valueOf(flag);
    }

    public Object invoke() {
        Boolean item = this.invokeTyped();
        return item;
    }
}
