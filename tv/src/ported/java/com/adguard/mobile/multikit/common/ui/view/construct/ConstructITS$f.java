package com.adguard.mobile.multikit.common.ui.view.construct;

/** ConstructITS.kt */
public final class ConstructITS$f extends kotlin.jvm.internal.r implements B6.a {
    public final com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS e;

    public ConstructITS$f(com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS constructITS) {
        super(0);
        this.e = constructITS;
    }

    public final Boolean invokeTyped() {
        com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS constructITS = this.e;
        boolean flag = ((android.view.View) constructITS).isEnabled();
        return Boolean.valueOf(flag);
    }

    public Object invoke() {
        Boolean item = this.invokeTyped();
        return item;
    }
}
