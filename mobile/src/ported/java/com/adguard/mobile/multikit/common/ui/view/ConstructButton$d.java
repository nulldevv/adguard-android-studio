package com.adguard.mobile.multikit.common.ui.view;

/** ConstructButton.kt */
public final class ConstructButton$d extends kotlin.jvm.internal.r implements t7.a {
    public final com.adguard.mobile.multikit.common.ui.view.ConstructButton e;

    public ConstructButton$d(com.adguard.mobile.multikit.common.ui.view.ConstructButton constructButton) {
        super(0);
        this.e = constructButton;
    }

    public final Boolean invokeTyped() {
        com.adguard.mobile.multikit.common.ui.view.ConstructButton constructButton = this.e;
        boolean flag = ((android.view.View) constructButton).isEnabled();
        return Boolean.valueOf(flag);
    }

    public Object invoke() {
        Boolean item = this.invokeTyped();
        return item;
    }
}
