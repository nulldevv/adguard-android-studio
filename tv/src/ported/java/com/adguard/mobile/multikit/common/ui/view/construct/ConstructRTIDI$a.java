package com.adguard.mobile.multikit.common.ui.view.construct;

/** ConstructRTIDI.kt */
public final class ConstructRTIDI$a extends kotlin.jvm.internal.n implements kotlin.jvm.functions.Function1 {
    public ConstructRTIDI$a(Object object) {
        super(1, object, com.adguard.mobile.multikit.common.ui.view.construct.ConstructRTIDI.class, "findViewById", "findViewById(I)Landroid/view/View;", 0);
    }

    public Object invoke(Object object) {
        Number number = (Number) object;
        int value = number.intValue();
        android.view.View view = this.t(value);
        return view;
    }

    public final android.view.View t(int value) {
        Object object = this.receiver;
        com.adguard.mobile.multikit.common.ui.view.construct.ConstructRTIDI constructRTIDI = (com.adguard.mobile.multikit.common.ui.view.construct.ConstructRTIDI) object;
        return ((android.view.View) constructRTIDI).findViewById(value);
    }
}
