package com.adguard.android.ui.view;

/** ConstructIEII.kt */
public final class ConstructIEII$c extends kotlin.jvm.internal.n implements kotlin.jvm.functions.Function1 {
    public ConstructIEII$c(Object object) {
        super(1, object, com.adguard.android.ui.view.ConstructIEII.class, "findViewById", "findViewById(I)Landroid/view/View;", 0);
    }

    public final com.adguard.mobile.multikit.common.ui.view.ConstructEditText b(int value) {
        Object object = this.receiver;
        com.adguard.android.ui.view.ConstructIEII constructIEII = (com.adguard.android.ui.view.ConstructIEII) object;
        android.view.View view = ((android.view.View) constructIEII).findViewById(value);
        return (com.adguard.mobile.multikit.common.ui.view.ConstructEditText) view;
    }

    public Object invoke(Object object) {
        Number number = (Number) object;
        int value = number.intValue();
        com.adguard.mobile.multikit.common.ui.view.ConstructEditText constructEditText = this.b(value);
        return constructEditText;
    }
}
