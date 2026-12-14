package com.adguard.mobile.multikit.common.ui.view.construct;

/** ConstructITI.kt */
public final class ConstructITI$a extends kotlin.jvm.internal.n implements kotlin.jvm.functions.Function1 {
    public ConstructITI$a(Object object) {
        super(1, object, com.adguard.mobile.multikit.common.ui.view.construct.ConstructITI.class, "findViewById", "findViewById(I)Landroid/view/View;", 0);
    }

    public Object invoke(Object object) {
        Number number = (Number) object;
        int value = number.intValue();
        android.view.View view = this.t(value);
        return view;
    }

    public final android.view.View t(int value) {
        Object object = this.receiver;
        com.adguard.mobile.multikit.common.ui.view.construct.ConstructITI constructITI = (com.adguard.mobile.multikit.common.ui.view.construct.ConstructITI) object;
        return ((android.view.View) constructITI).findViewById(value);
    }
}
