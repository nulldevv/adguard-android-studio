package com.adguard.mobile.multikit.common.ui.view.construct;

/** ConstructCITI.kt */
public final class ConstructCITI$a extends kotlin.jvm.internal.n implements kotlin.jvm.functions.Function1 {
    public ConstructCITI$a(Object object) {
        super(1, object, com.adguard.mobile.multikit.common.ui.view.construct.ConstructCITI.class, "findViewById", "findViewById(I)Landroid/view/View;", 0);
    }

    public Object invoke(Object object) {
        Number number = (Number) object;
        int value = number.intValue();
        android.view.View view = this.t(value);
        return view;
    }

    public final android.view.View t(int value) {
        Object object = this.receiver;
        com.adguard.mobile.multikit.common.ui.view.construct.ConstructCITI constructCITI = (com.adguard.mobile.multikit.common.ui.view.construct.ConstructCITI) object;
        return ((android.view.View) constructCITI).findViewById(value);
    }
}
