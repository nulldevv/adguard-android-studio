package com.adguard.mobile.multikit.common.ui.view.construct;

/** ConstructLEIT.kt */
public final class ConstructLEIT$d extends kotlin.jvm.internal.n implements kotlin.jvm.functions.Function1 {
    public ConstructLEIT$d(Object object) {
        super(1, object, com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT.class, "findViewById", "findViewById(I)Landroid/view/View;", 0);
    }

    public Object invoke(Object object) {
        Number number = (Number) object;
        int value = number.intValue();
        android.widget.TextView textView = this.t(value);
        return textView;
    }

    public final android.widget.TextView t(int value) {
        Object object = this.receiver;
        com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT constructLEIT = (com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) object;
        android.view.View view = ((android.view.View) constructLEIT).findViewById(value);
        return (android.widget.TextView) view;
    }
}
