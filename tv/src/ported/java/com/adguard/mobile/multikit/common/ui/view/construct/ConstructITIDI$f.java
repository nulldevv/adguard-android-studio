package com.adguard.mobile.multikit.common.ui.view.construct;

/** ConstructITIDI.kt */
public final class ConstructITIDI$f extends kotlin.jvm.internal.r implements B6.a {
    public final com.adguard.mobile.multikit.common.ui.view.construct.ConstructITIDI e;

    public ConstructITIDI$f(com.adguard.mobile.multikit.common.ui.view.construct.ConstructITIDI constructITIDI) {
        super(0);
        this.e = constructITIDI;
    }

    public final Boolean invokeTyped() {
        com.adguard.mobile.multikit.common.ui.view.construct.ConstructITIDI constructITIDI = this.e;
        boolean flag = ((android.view.View) constructITIDI).isEnabled();
        return Boolean.valueOf(flag);
    }

    public Object invoke() {
        Boolean item = this.invokeTyped();
        return item;
    }
}
