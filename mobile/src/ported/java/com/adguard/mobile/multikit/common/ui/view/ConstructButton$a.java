package com.adguard.mobile.multikit.common.ui.view;

/** ConstructButton.kt */
public final class ConstructButton$a extends kotlin.jvm.internal.n implements kotlin.jvm.functions.Function1 {
    public ConstructButton$a(Object object) {
        super(1, object, com.adguard.mobile.multikit.common.ui.view.ConstructButton.class, "findViewById", "findViewById(I)Landroid/view/View;", 0);
    }

    public final android.view.View b(int value) {
        Object object = this.receiver;
        com.adguard.mobile.multikit.common.ui.view.ConstructButton constructButton = (com.adguard.mobile.multikit.common.ui.view.ConstructButton) object;
        return ((android.view.View) constructButton).findViewById(value);
    }

    public Object invoke(Object object) {
        Number number = (Number) object;
        int value = number.intValue();
        android.view.View view = this.b(value);
        return view;
    }
}
