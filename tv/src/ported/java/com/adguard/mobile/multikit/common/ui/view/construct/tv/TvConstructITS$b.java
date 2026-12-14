package com.adguard.mobile.multikit.common.ui.view.construct.tv;

/** TvConstructITS.kt */
public final class TvConstructITS$b extends kotlin.jvm.internal.n implements kotlin.jvm.functions.Function1 {
    public TvConstructITS$b(Object object) {
        super(1, object, com.adguard.mobile.multikit.common.ui.view.construct.tv.TvConstructITS.class, "findViewById", "findViewById(I)Landroid/view/View;", 0);
    }

    public Object invoke(Object object) {
        Number number = (Number) object;
        int value = number.intValue();
        android.view.View view = this.t(value);
        return view;
    }

    public final android.view.View t(int value) {
        Object object = this.receiver;
        com.adguard.mobile.multikit.common.ui.view.construct.tv.TvConstructITS tvConstructITS = (com.adguard.mobile.multikit.common.ui.view.construct.tv.TvConstructITS) object;
        return ((android.view.View) tvConstructITS).findViewById(value);
    }
}
