package com.adguard.mobile.multikit.common.ui.view.construct;

/** ConstructITIDI.kt */
public final class ConstructITIDI$a extends kotlin.jvm.internal.n implements kotlin.jvm.functions.Function1 {
    public ConstructITIDI$a(Object object) {
        super(1, object, com.adguard.mobile.multikit.common.ui.view.construct.ConstructITIDI.class, "findViewById", "findViewById(I)Landroid/view/View;", 0);
    }

    public final com.adguard.mobile.multikit.common.ui.view.AnimationView b(int value) {
        Object object = this.receiver;
        com.adguard.mobile.multikit.common.ui.view.construct.ConstructITIDI constructITIDI = (com.adguard.mobile.multikit.common.ui.view.construct.ConstructITIDI) object;
        android.view.View view = ((android.view.View) constructITIDI).findViewById(value);
        return (com.adguard.mobile.multikit.common.ui.view.AnimationView) view;
    }

    public Object invoke(Object object) {
        Number number = (Number) object;
        int value = number.intValue();
        com.adguard.mobile.multikit.common.ui.view.AnimationView animationView = this.b(value);
        return animationView;
    }
}
