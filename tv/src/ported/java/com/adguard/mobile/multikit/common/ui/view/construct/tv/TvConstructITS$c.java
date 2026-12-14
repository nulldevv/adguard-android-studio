package com.adguard.mobile.multikit.common.ui.view.construct.tv;

/** TvConstructITS.kt */
public final class TvConstructITS$c extends kotlin.jvm.internal.n implements kotlin.jvm.functions.Function1 {
    public TvConstructITS$c(Object object) {
        super(1, object, com.adguard.mobile.multikit.common.ui.view.construct.tv.TvConstructITS.class, "findViewById", "findViewById(I)Landroid/view/View;", 0);
    }

    public Object invoke(Object object) {
        Number number = (Number) object;
        int value = number.intValue();
        com.google.android.material.materialswitch.MaterialSwitch materialSwitch = this.t(value);
        return materialSwitch;
    }

    public final com.google.android.material.materialswitch.MaterialSwitch t(int value) {
        Object object = this.receiver;
        com.adguard.mobile.multikit.common.ui.view.construct.tv.TvConstructITS tvConstructITS = (com.adguard.mobile.multikit.common.ui.view.construct.tv.TvConstructITS) object;
        android.view.View view = ((android.view.View) tvConstructITS).findViewById(value);
        return (com.google.android.material.materialswitch.MaterialSwitch) view;
    }
}
