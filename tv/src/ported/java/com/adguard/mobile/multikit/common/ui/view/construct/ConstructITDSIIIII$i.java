package com.adguard.mobile.multikit.common.ui.view.construct;

/** ConstructITDSIIIII.kt */
public final class ConstructITDSIIIII$i extends kotlin.jvm.internal.n implements kotlin.jvm.functions.Function1 {
    public ConstructITDSIIIII$i(Object object) {
        super(1, object, com.adguard.mobile.multikit.common.ui.view.construct.ConstructITDSIIIII.class, "findViewById", "findViewById(I)Landroid/view/View;", 0);
    }

    public Object invoke(Object object) {
        Number number = (Number) object;
        int value = number.intValue();
        android.view.View view = this.t(value);
        return view;
    }

    public final android.view.View t(int value) {
        Object object = this.receiver;
        com.adguard.mobile.multikit.common.ui.view.construct.ConstructITDSIIIII constructITDSIIIII = (com.adguard.mobile.multikit.common.ui.view.construct.ConstructITDSIIIII) object;
        return ((android.view.View) constructITDSIIIII).findViewById(value);
    }
}
