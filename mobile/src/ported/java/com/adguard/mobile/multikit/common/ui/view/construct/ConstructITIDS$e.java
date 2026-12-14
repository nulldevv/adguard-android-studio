package com.adguard.mobile.multikit.common.ui.view.construct;

/** ConstructITIDS.kt */
public final class ConstructITIDS$e extends kotlin.jvm.internal.n implements kotlin.jvm.functions.Function1 {
    public ConstructITIDS$e(Object object) {
        super(1, object, com.adguard.mobile.multikit.common.ui.view.construct.ConstructITIDS.class, "findViewById", "findViewById(I)Landroid/view/View;", 0);
    }

    public final android.view.View b(int value) {
        Object object = this.receiver;
        com.adguard.mobile.multikit.common.ui.view.construct.ConstructITIDS constructITIDS = (com.adguard.mobile.multikit.common.ui.view.construct.ConstructITIDS) object;
        return ((android.view.View) constructITIDS).findViewById(value);
    }

    public Object invoke(Object object) {
        Number number = (Number) object;
        int value = number.intValue();
        android.view.View view = this.b(value);
        return view;
    }
}
