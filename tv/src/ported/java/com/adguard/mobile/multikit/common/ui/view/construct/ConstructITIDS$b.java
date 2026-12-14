package com.adguard.mobile.multikit.common.ui.view.construct;

/** ConstructITIDS.kt */
public final class ConstructITIDS$b extends kotlin.jvm.internal.n implements kotlin.jvm.functions.Function1 {
    public ConstructITIDS$b(Object object) {
        super(1, object, com.adguard.mobile.multikit.common.ui.view.construct.ConstructITIDS.class, "findViewById", "findViewById(I)Landroid/view/View;", 0);
    }

    public Object invoke(Object object) {
        Number number = (Number) object;
        int value = number.intValue();
        android.view.View view = this.t(value);
        return view;
    }

    public final android.view.View t(int value) {
        Object object = this.receiver;
        com.adguard.mobile.multikit.common.ui.view.construct.ConstructITIDS constructITIDS = (com.adguard.mobile.multikit.common.ui.view.construct.ConstructITIDS) object;
        return ((android.view.View) constructITIDS).findViewById(value);
    }
}
