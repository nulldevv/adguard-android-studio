package com.adguard.mobile.multikit.common.ui.view.construct;

/** ConstructRTIDI.kt */
public final class ConstructRTIDI$e extends kotlin.jvm.internal.r implements t7.a {
    public final com.adguard.mobile.multikit.common.ui.view.construct.ConstructRTIDI e;

    public ConstructRTIDI$e(com.adguard.mobile.multikit.common.ui.view.construct.ConstructRTIDI constructRTIDI) {
        super(0);
        this.e = constructRTIDI;
    }

    public final Boolean invokeTyped() {
        com.adguard.mobile.multikit.common.ui.view.construct.ConstructRTIDI constructRTIDI = this.e;
        boolean flag = ((android.view.View) constructRTIDI).isEnabled();
        return Boolean.valueOf(flag);
    }

    public Object invoke() {
        Boolean item = this.invokeTyped();
        return item;
    }
}
