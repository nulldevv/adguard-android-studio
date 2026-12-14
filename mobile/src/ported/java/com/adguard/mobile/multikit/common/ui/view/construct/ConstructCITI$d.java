package com.adguard.mobile.multikit.common.ui.view.construct;

/** ConstructCITI.kt */
public final class ConstructCITI$d extends kotlin.jvm.internal.n implements kotlin.jvm.functions.Function1 {
    public ConstructCITI$d(Object object) {
        super(1, object, com.adguard.mobile.multikit.common.ui.view.construct.ConstructCITI.class, "findViewById", "findViewById(I)Landroid/view/View;", 0);
    }

    public final com.adguard.mobile.multikit.common.ui.view.AnimationView b(int value) {
        Object object = this.receiver;
        com.adguard.mobile.multikit.common.ui.view.construct.ConstructCITI constructCITI = (com.adguard.mobile.multikit.common.ui.view.construct.ConstructCITI) object;
        android.view.View view = ((android.view.View) constructCITI).findViewById(value);
        return (com.adguard.mobile.multikit.common.ui.view.AnimationView) view;
    }

    public Object invoke(Object object) {
        Number number = (Number) object;
        int value = number.intValue();
        com.adguard.mobile.multikit.common.ui.view.AnimationView animationView = this.b(value);
        return animationView;
    }
}
