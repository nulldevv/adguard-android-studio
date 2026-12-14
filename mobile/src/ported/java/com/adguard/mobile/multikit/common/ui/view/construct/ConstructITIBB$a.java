package com.adguard.mobile.multikit.common.ui.view.construct;

/** ConstructITIBB.kt */
public final class ConstructITIBB$a extends kotlin.jvm.internal.n implements kotlin.jvm.functions.Function1 {
    public ConstructITIBB$a(Object object) {
        super(1, object, com.adguard.mobile.multikit.common.ui.view.construct.ConstructITIBB.class, "findViewById", "findViewById(I)Landroid/view/View;", 0);
    }

    public final android.view.View b(int value) {
        Object object = this.receiver;
        com.adguard.mobile.multikit.common.ui.view.construct.ConstructITIBB constructITIBB = (com.adguard.mobile.multikit.common.ui.view.construct.ConstructITIBB) object;
        return ((android.view.View) constructITIBB).findViewById(value);
    }

    public Object invoke(Object object) {
        Number number = (Number) object;
        int value = number.intValue();
        android.view.View view = this.b(value);
        return view;
    }
}
