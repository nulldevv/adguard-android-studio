package com.adguard.mobile.multikit.common.ui.view.construct;

/** ConstructCITI.kt */
public final class ConstructCITI$c extends kotlin.jvm.internal.n implements kotlin.jvm.functions.Function1 {
    public ConstructCITI$c(Object object) {
        super(1, object, com.adguard.mobile.multikit.common.ui.view.construct.ConstructCITI.class, "findViewById", "findViewById(I)Landroid/view/View;", 0);
    }

    public final android.view.View b(int value) {
        Object object = this.receiver;
        com.adguard.mobile.multikit.common.ui.view.construct.ConstructCITI constructCITI = (com.adguard.mobile.multikit.common.ui.view.construct.ConstructCITI) object;
        return ((android.view.View) constructCITI).findViewById(value);
    }

    public Object invoke(Object object) {
        Number number = (Number) object;
        int value = number.intValue();
        android.view.View view = this.b(value);
        return view;
    }
}
