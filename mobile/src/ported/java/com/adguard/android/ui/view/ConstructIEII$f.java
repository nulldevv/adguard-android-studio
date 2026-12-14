package com.adguard.android.ui.view;

/** ConstructIEII.kt */
public final class ConstructIEII$f extends kotlin.jvm.internal.r implements t7.a {
    public final com.adguard.android.ui.view.ConstructIEII e;

    public ConstructIEII$f(com.adguard.android.ui.view.ConstructIEII constructIEII) {
        super(0);
        this.e = constructIEII;
    }

    public final Boolean invokeTyped() {
        com.adguard.android.ui.view.ConstructIEII constructIEII = this.e;
        boolean flag = ((android.view.View) constructIEII).isEnabled();
        return Boolean.valueOf(flag);
    }

    public Object invoke() {
        Boolean item = this.invokeTyped();
        return item;
    }
}
