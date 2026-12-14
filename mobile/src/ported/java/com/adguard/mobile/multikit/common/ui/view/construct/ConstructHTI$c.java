package com.adguard.mobile.multikit.common.ui.view.construct;

/** ConstructHTI.kt */
public final class ConstructHTI$c extends kotlin.jvm.internal.n implements kotlin.jvm.functions.Function1 {
    public ConstructHTI$c(Object object) {
        super(1, object, com.adguard.mobile.multikit.common.ui.view.construct.ConstructHTI.class, "findViewById", "findViewById(I)Landroid/view/View;", 0);
    }

    public final com.adguard.mobile.multikit.common.ui.view.AnimationView b(int value) {
        Object object = this.receiver;
        com.adguard.mobile.multikit.common.ui.view.construct.ConstructHTI constructHTI = (com.adguard.mobile.multikit.common.ui.view.construct.ConstructHTI) object;
        android.view.View view = ((android.view.View) constructHTI).findViewById(value);
        return (com.adguard.mobile.multikit.common.ui.view.AnimationView) view;
    }

    public Object invoke(Object object) {
        Number number = (Number) object;
        int value = number.intValue();
        com.adguard.mobile.multikit.common.ui.view.AnimationView animationView = this.b(value);
        return animationView;
    }
}
