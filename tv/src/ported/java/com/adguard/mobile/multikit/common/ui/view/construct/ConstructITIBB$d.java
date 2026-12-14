package com.adguard.mobile.multikit.common.ui.view.construct;

/** ConstructITIBB.kt */
public final class ConstructITIBB$d extends kotlin.jvm.internal.n implements kotlin.jvm.functions.Function1 {
    public ConstructITIBB$d(Object object) {
        super(1, object, com.adguard.mobile.multikit.common.ui.view.construct.ConstructITIBB.class, "findViewById", "findViewById(I)Landroid/view/View;", 0);
    }

    public Object invoke(Object object) {
        Number number = (Number) object;
        int value = number.intValue();
        android.widget.Button button = this.t(value);
        return button;
    }

    public final android.widget.Button t(int value) {
        Object object = this.receiver;
        com.adguard.mobile.multikit.common.ui.view.construct.ConstructITIBB constructITIBB = (com.adguard.mobile.multikit.common.ui.view.construct.ConstructITIBB) object;
        android.view.View view = ((android.view.View) constructITIBB).findViewById(value);
        return (android.widget.Button) view;
    }
}
