package com.adguard.mobile.multikit.common.ui.view.construct;

/** ConstructITIDS.kt */
public final class ConstructITIDS$a extends kotlin.jvm.internal.n implements kotlin.jvm.functions.Function1 {
    public ConstructITIDS$a(Object object) {
        super(1, object, com.adguard.mobile.multikit.common.ui.view.construct.ConstructITIDS.class, "findViewById", "findViewById(I)Landroid/view/View;", 0);
    }

    public Object invoke(Object object) {
        Number number = (Number) object;
        int value = number.intValue();
        com.adguard.mobile.multikit.common.ui.view.AnimationView animationView = this.t(value);
        return animationView;
    }

    public final com.adguard.mobile.multikit.common.ui.view.AnimationView t(int value) {
        Object object = this.receiver;
        com.adguard.mobile.multikit.common.ui.view.construct.ConstructITIDS constructITIDS = (com.adguard.mobile.multikit.common.ui.view.construct.ConstructITIDS) object;
        android.view.View view = ((android.view.View) constructITIDS).findViewById(value);
        return (com.adguard.mobile.multikit.common.ui.view.AnimationView) view;
    }
}
