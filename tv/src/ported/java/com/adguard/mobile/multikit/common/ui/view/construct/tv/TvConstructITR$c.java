package com.adguard.mobile.multikit.common.ui.view.construct.tv;

/** TvConstructITR.kt */
public final class TvConstructITR$c extends kotlin.jvm.internal.n implements kotlin.jvm.functions.Function1 {
    public TvConstructITR$c(Object object) {
        super(1, object, com.adguard.mobile.multikit.common.ui.view.construct.tv.TvConstructITR.class, "findViewById", "findViewById(I)Landroid/view/View;", 0);
    }

    public Object invoke(Object object) {
        Number number = (Number) object;
        int value = number.intValue();
        com.adguard.mobile.multikit.common.ui.view.AnimationView animationView = this.t(value);
        return animationView;
    }

    public final com.adguard.mobile.multikit.common.ui.view.AnimationView t(int value) {
        Object object = this.receiver;
        com.adguard.mobile.multikit.common.ui.view.construct.tv.TvConstructITR tvConstructITR = (com.adguard.mobile.multikit.common.ui.view.construct.tv.TvConstructITR) object;
        android.view.View view = ((android.view.View) tvConstructITR).findViewById(value);
        return (com.adguard.mobile.multikit.common.ui.view.AnimationView) view;
    }
}
