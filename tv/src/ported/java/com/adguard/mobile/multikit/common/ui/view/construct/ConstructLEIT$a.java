package com.adguard.mobile.multikit.common.ui.view.construct;

/** ConstructLEIT.kt */
public final class ConstructLEIT$a extends kotlin.jvm.internal.n implements kotlin.jvm.functions.Function1 {
    public ConstructLEIT$a(Object object) {
        super(1, object, com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT.class, "findViewById", "findViewById(I)Landroid/view/View;", 0);
    }

    public Object invoke(Object object) {
        Number number = (Number) object;
        int value = number.intValue();
        com.adguard.mobile.multikit.common.ui.view.AnimationView animationView = this.t(value);
        return animationView;
    }

    public final com.adguard.mobile.multikit.common.ui.view.AnimationView t(int value) {
        Object object = this.receiver;
        com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT constructLEIT = (com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) object;
        android.view.View view = ((android.view.View) constructLEIT).findViewById(value);
        return (com.adguard.mobile.multikit.common.ui.view.AnimationView) view;
    }
}
