package com.adguard.mobile.multikit.common.ui.view.construct;

/** ConstructITIP.kt */
public final class ConstructITIP$b extends kotlin.jvm.internal.n implements kotlin.jvm.functions.Function1 {
    public ConstructITIP$b(Object object) {
        super(1, object, com.adguard.mobile.multikit.common.ui.view.construct.ConstructITIP.class, "findViewById", "findViewById(I)Landroid/view/View;", 0);
    }

    public final android.view.View b(int value) {
        Object object = this.receiver;
        com.adguard.mobile.multikit.common.ui.view.construct.ConstructITIP constructITIP = (com.adguard.mobile.multikit.common.ui.view.construct.ConstructITIP) object;
        return ((android.view.View) constructITIP).findViewById(value);
    }

    public Object invoke(Object object) {
        Number number = (Number) object;
        int value = number.intValue();
        android.view.View view = this.b(value);
        return view;
    }
}
