package com.adguard.mobile.multikit.common.ui.view.construct;

/** ConstructITIP.kt */
public final class ConstructITIP$d extends kotlin.jvm.internal.n implements kotlin.jvm.functions.Function1 {
    public ConstructITIP$d(Object object) {
        super(1, object, com.adguard.mobile.multikit.common.ui.view.construct.ConstructITIP.class, "findViewById", "findViewById(I)Landroid/view/View;", 0);
    }

    public Object invoke(Object object) {
        Number number = (Number) object;
        int value = number.intValue();
        android.view.View view = this.t(value);
        return view;
    }

    public final android.view.View t(int value) {
        Object object = this.receiver;
        com.adguard.mobile.multikit.common.ui.view.construct.ConstructITIP constructITIP = (com.adguard.mobile.multikit.common.ui.view.construct.ConstructITIP) object;
        return ((android.view.View) constructITIP).findViewById(value);
    }
}
