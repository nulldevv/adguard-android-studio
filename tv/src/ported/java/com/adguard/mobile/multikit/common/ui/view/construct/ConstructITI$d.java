package com.adguard.mobile.multikit.common.ui.view.construct;

/** ConstructITI.kt */
public final class ConstructITI$d extends kotlin.jvm.internal.r implements B6.a {
    public final com.adguard.mobile.multikit.common.ui.view.construct.ConstructITI e;

    public ConstructITI$d(com.adguard.mobile.multikit.common.ui.view.construct.ConstructITI constructITI) {
        super(0);
        this.e = constructITI;
    }

    public final Boolean invokeTyped() {
        com.adguard.mobile.multikit.common.ui.view.construct.ConstructITI constructITI = this.e;
        boolean flag = ((android.view.View) constructITI).isEnabled();
        return Boolean.valueOf(flag);
    }

    public Object invoke() {
        Boolean item = this.invokeTyped();
        return item;
    }
}
