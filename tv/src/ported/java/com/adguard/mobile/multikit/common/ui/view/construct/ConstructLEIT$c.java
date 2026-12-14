package com.adguard.mobile.multikit.common.ui.view.construct;

/** ConstructLEIT.kt */
public final class ConstructLEIT$c extends kotlin.jvm.internal.n implements kotlin.jvm.functions.Function1 {
    public ConstructLEIT$c(Object object) {
        super(1, object, com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT.class, "findViewById", "findViewById(I)Landroid/view/View;", 0);
    }

    public Object invoke(Object object) {
        Number number = (Number) object;
        int value = number.intValue();
        com.adguard.mobile.multikit.common.ui.view.ConstructEditText constructEditText = this.t(value);
        return constructEditText;
    }

    public final com.adguard.mobile.multikit.common.ui.view.ConstructEditText t(int value) {
        Object object = this.receiver;
        com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT constructLEIT = (com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) object;
        android.view.View view = ((android.view.View) constructLEIT).findViewById(value);
        return (com.adguard.mobile.multikit.common.ui.view.ConstructEditText) view;
    }
}
