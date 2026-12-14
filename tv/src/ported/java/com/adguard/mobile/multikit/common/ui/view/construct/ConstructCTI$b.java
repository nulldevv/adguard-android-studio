package com.adguard.mobile.multikit.common.ui.view.construct;

/** ConstructCTI.kt */
public final class ConstructCTI$b extends kotlin.jvm.internal.n implements kotlin.jvm.functions.Function1 {
    public ConstructCTI$b(Object object) {
        super(1, object, com.adguard.mobile.multikit.common.ui.view.construct.ConstructCTI.class, "findViewById", "findViewById(I)Landroid/view/View;", 0);
    }

    public Object invoke(Object object) {
        Number number = (Number) object;
        int value = number.intValue();
        android.view.View view = this.t(value);
        return view;
    }

    public final android.view.View t(int value) {
        Object object = this.receiver;
        com.adguard.mobile.multikit.common.ui.view.construct.ConstructCTI constructCTI = (com.adguard.mobile.multikit.common.ui.view.construct.ConstructCTI) object;
        return ((android.view.View) constructCTI).findViewById(value);
    }
}
