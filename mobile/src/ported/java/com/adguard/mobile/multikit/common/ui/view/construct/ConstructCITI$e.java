package com.adguard.mobile.multikit.common.ui.view.construct;

/** ConstructCITI.kt */
public final class ConstructCITI$e extends kotlin.jvm.internal.r implements t7.a {
    public final com.adguard.mobile.multikit.common.ui.view.construct.ConstructCITI e;

    public ConstructCITI$e(com.adguard.mobile.multikit.common.ui.view.construct.ConstructCITI constructCITI) {
        super(0);
        this.e = constructCITI;
    }

    public final Boolean invokeTyped() {
        com.adguard.mobile.multikit.common.ui.view.construct.ConstructCITI constructCITI = this.e;
        boolean flag = ((android.view.View) constructCITI).isEnabled();
        return Boolean.valueOf(flag);
    }

    public Object invoke() {
        Boolean item = this.invokeTyped();
        return item;
    }
}
