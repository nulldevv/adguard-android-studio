package com.adguard.mobile.multikit.common.ui.view.construct;

/** ConstructITI.kt */
public final class ConstructITI$b extends kotlin.jvm.internal.n implements kotlin.jvm.functions.Function1 {
    public ConstructITI$b(Object object) {
        super(1, object, com.adguard.mobile.multikit.common.ui.view.construct.ConstructITI.class, "findViewById", "findViewById(I)Landroid/view/View;", 0);
    }

    public final com.adguard.mobile.multikit.common.ui.view.AnimationView b(int value) {
        Object object = this.receiver;
        com.adguard.mobile.multikit.common.ui.view.construct.ConstructITI constructITI = (com.adguard.mobile.multikit.common.ui.view.construct.ConstructITI) object;
        android.view.View view = ((android.view.View) constructITI).findViewById(value);
        return (com.adguard.mobile.multikit.common.ui.view.AnimationView) view;
    }

    public Object invoke(Object object) {
        Number number = (Number) object;
        int value = number.intValue();
        com.adguard.mobile.multikit.common.ui.view.AnimationView animationView = this.b(value);
        return animationView;
    }
}
