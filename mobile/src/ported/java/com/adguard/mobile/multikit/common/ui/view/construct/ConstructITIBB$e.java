package com.adguard.mobile.multikit.common.ui.view.construct;

/** ConstructITIBB.kt */
public final class ConstructITIBB$e extends kotlin.jvm.internal.n implements kotlin.jvm.functions.Function1 {
    public ConstructITIBB$e(Object object) {
        super(1, object, com.adguard.mobile.multikit.common.ui.view.construct.ConstructITIBB.class, "findViewById", "findViewById(I)Landroid/view/View;", 0);
    }

    public final android.widget.Button b(int value) {
        Object object = this.receiver;
        com.adguard.mobile.multikit.common.ui.view.construct.ConstructITIBB constructITIBB = (com.adguard.mobile.multikit.common.ui.view.construct.ConstructITIBB) object;
        android.view.View view = ((android.view.View) constructITIBB).findViewById(value);
        return (android.widget.Button) view;
    }

    public Object invoke(Object object) {
        Number number = (Number) object;
        int value = number.intValue();
        android.widget.Button button = this.b(value);
        return button;
    }
}
