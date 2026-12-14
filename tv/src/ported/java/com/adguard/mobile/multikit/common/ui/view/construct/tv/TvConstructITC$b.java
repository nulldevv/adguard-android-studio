package com.adguard.mobile.multikit.common.ui.view.construct.tv;

/** TvConstructITC.kt */
public final class TvConstructITC$b extends kotlin.jvm.internal.n implements kotlin.jvm.functions.Function1 {
    public TvConstructITC$b(Object object) {
        super(1, object, com.adguard.mobile.multikit.common.ui.view.construct.tv.TvConstructITC.class, "findViewById", "findViewById(I)Landroid/view/View;", 0);
    }

    public Object invoke(Object object) {
        Number number = (Number) object;
        int value = number.intValue();
        android.view.View view = this.t(value);
        return view;
    }

    public final android.view.View t(int value) {
        Object object = this.receiver;
        com.adguard.mobile.multikit.common.ui.view.construct.tv.TvConstructITC tvConstructITC = (com.adguard.mobile.multikit.common.ui.view.construct.tv.TvConstructITC) object;
        return ((android.view.View) tvConstructITC).findViewById(value);
    }
}
