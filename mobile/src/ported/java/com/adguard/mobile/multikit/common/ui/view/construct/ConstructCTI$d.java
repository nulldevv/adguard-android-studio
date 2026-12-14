package com.adguard.mobile.multikit.common.ui.view.construct;

/** ConstructCTI.kt */
public final class ConstructCTI$d extends kotlin.jvm.internal.r implements t7.a {
    public final com.adguard.mobile.multikit.common.ui.view.construct.ConstructCTI e;

    public ConstructCTI$d(com.adguard.mobile.multikit.common.ui.view.construct.ConstructCTI constructCTI) {
        super(0);
        this.e = constructCTI;
    }

    public final Boolean invokeTyped() {
        com.adguard.mobile.multikit.common.ui.view.construct.ConstructCTI constructCTI = this.e;
        boolean flag = ((android.view.View) constructCTI).isEnabled();
        return Boolean.valueOf(flag);
    }

    public Object invoke() {
        Boolean item = this.invokeTyped();
        return item;
    }
}
