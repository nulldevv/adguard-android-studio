package com.adguard.mobile.multikit.common.ui.view.construct;

/** ConstructITS.kt */
public final class ConstructITS$e extends kotlin.jvm.internal.n implements kotlin.jvm.functions.Function1 {
    public ConstructITS$e(Object object) {
        super(1, object, com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS.class, "findViewById", "findViewById(I)Landroid/view/View;", 0);
    }

    public Object invoke(Object object) {
        Number number = (Number) object;
        int value = number.intValue();
        com.adguard.mobile.multikit.common.ui.view.ConstructSwitch constructSwitch = this.t(value);
        return constructSwitch;
    }

    public final com.adguard.mobile.multikit.common.ui.view.ConstructSwitch t(int value) {
        Object object = this.receiver;
        com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS constructITS = (com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS) object;
        android.view.View view = ((android.view.View) constructITS).findViewById(value);
        return (com.adguard.mobile.multikit.common.ui.view.ConstructSwitch) view;
    }
}
