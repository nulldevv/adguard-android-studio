package com.adguard.mobile.multikit.common.ui.view.construct;

/** ConstructITS.kt */
public final class ConstructITS$b extends kotlin.jvm.internal.n implements kotlin.jvm.functions.Function1 {
    public ConstructITS$b(Object object) {
        super(1, object, com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS.class, "findViewById", "findViewById(I)Landroid/view/View;", 0);
    }

    public Object invoke(Object object) {
        Number number = (Number) object;
        int value = number.intValue();
        android.view.View view = this.t(value);
        return view;
    }

    public final android.view.View t(int value) {
        Object object = this.receiver;
        com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS constructITS = (com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS) object;
        return ((android.view.View) constructITS).findViewById(value);
    }
}
