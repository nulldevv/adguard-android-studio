package com.adguard.mobile.multikit.common.ui.view.construct;

/** ConstructRTI.kt */
public final class ConstructRTI$d extends kotlin.jvm.internal.r implements t7.a {
    public final com.adguard.mobile.multikit.common.ui.view.construct.ConstructRTI e;

    public ConstructRTI$d(com.adguard.mobile.multikit.common.ui.view.construct.ConstructRTI constructRTI) {
        super(0);
        this.e = constructRTI;
    }

    public final Boolean invokeTyped() {
        com.adguard.mobile.multikit.common.ui.view.construct.ConstructRTI constructRTI = this.e;
        boolean flag = ((android.view.View) constructRTI).isEnabled();
        return Boolean.valueOf(flag);
    }

    public Object invoke() {
        Boolean item = this.invokeTyped();
        return item;
    }
}
