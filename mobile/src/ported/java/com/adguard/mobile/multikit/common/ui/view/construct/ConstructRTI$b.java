package com.adguard.mobile.multikit.common.ui.view.construct;

/** ConstructRTI.kt */
public final class ConstructRTI$b extends kotlin.jvm.internal.n implements kotlin.jvm.functions.Function1 {
    public ConstructRTI$b(Object object) {
        super(1, object, com.adguard.mobile.multikit.common.ui.view.construct.ConstructRTI.class, "findViewById", "findViewById(I)Landroid/view/View;", 0);
    }

    public final android.view.View b(int value) {
        Object object = this.receiver;
        com.adguard.mobile.multikit.common.ui.view.construct.ConstructRTI constructRTI = (com.adguard.mobile.multikit.common.ui.view.construct.ConstructRTI) object;
        return ((android.view.View) constructRTI).findViewById(value);
    }

    public Object invoke(Object object) {
        Number number = (Number) object;
        int value = number.intValue();
        android.view.View view = this.b(value);
        return view;
    }
}
