package com.adguard.mobile.multikit.common.ui.view.construct;

/** ConstructITIDI.kt */
public final class ConstructITIDI$d extends kotlin.jvm.internal.n implements kotlin.jvm.functions.Function1 {
    public ConstructITIDI$d(Object object) {
        super(1, object, com.adguard.mobile.multikit.common.ui.view.construct.ConstructITIDI.class, "findViewById", "findViewById(I)Landroid/view/View;", 0);
    }

    public final android.view.View b(int value) {
        Object object = this.receiver;
        com.adguard.mobile.multikit.common.ui.view.construct.ConstructITIDI constructITIDI = (com.adguard.mobile.multikit.common.ui.view.construct.ConstructITIDI) object;
        return ((android.view.View) constructITIDI).findViewById(value);
    }

    public Object invoke(Object object) {
        Number number = (Number) object;
        int value = number.intValue();
        android.view.View view = this.b(value);
        return view;
    }
}
