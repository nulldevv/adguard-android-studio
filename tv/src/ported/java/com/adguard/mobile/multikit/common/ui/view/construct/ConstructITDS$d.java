package com.adguard.mobile.multikit.common.ui.view.construct;

/** ConstructITDS.kt */
public final class ConstructITDS$d extends kotlin.jvm.internal.n implements kotlin.jvm.functions.Function1 {
    public ConstructITDS$d(Object object) {
        super(1, object, com.adguard.mobile.multikit.common.ui.view.construct.ConstructITDS.class, "findViewById", "findViewById(I)Landroid/view/View;", 0);
    }

    public Object invoke(Object object) {
        Number number = (Number) object;
        int value = number.intValue();
        android.view.View view = this.t(value);
        return view;
    }

    public final android.view.View t(int value) {
        Object object = this.receiver;
        com.adguard.mobile.multikit.common.ui.view.construct.ConstructITDS constructITDS = (com.adguard.mobile.multikit.common.ui.view.construct.ConstructITDS) object;
        return ((android.view.View) constructITDS).findViewById(value);
    }
}
