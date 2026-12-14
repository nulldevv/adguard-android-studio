package com.adguard.mobile.multikit.common.ui.view.construct;

/** ConstructHTI.kt */
public final class ConstructHTI$d extends kotlin.jvm.internal.r implements B6.a {
    public final com.adguard.mobile.multikit.common.ui.view.construct.ConstructHTI e;

    public ConstructHTI$d(com.adguard.mobile.multikit.common.ui.view.construct.ConstructHTI constructHTI) {
        super(0);
        this.e = constructHTI;
    }

    public final Boolean invokeTyped() {
        com.adguard.mobile.multikit.common.ui.view.construct.ConstructHTI constructHTI = this.e;
        boolean flag = ((android.view.View) constructHTI).isEnabled();
        return Boolean.valueOf(flag);
    }

    public Object invoke() {
        Boolean item = this.invokeTyped();
        return item;
    }
}
