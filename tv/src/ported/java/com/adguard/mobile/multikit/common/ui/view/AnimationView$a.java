package com.adguard.mobile.multikit.common.ui.view;

/** AnimationView.kt */
public final class AnimationView$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.mobile.multikit.common.ui.view.AnimationView e;

    public AnimationView$a(com.adguard.mobile.multikit.common.ui.view.AnimationView animationView) {
        super(1);
        this.e = animationView;
    }

    public final void a(android.content.res.TypedArray typedArray) {
        kotlin.jvm.internal.p.f((Object) typedArray, "$this$useStyledAttributes");
        com.adguard.mobile.multikit.common.ui.view.AnimationView animationView = this.e;
        int value = l2.i.c;
        boolean flag = typedArray.getBoolean(value, false);
        com.adguard.mobile.multikit.common.ui.view.AnimationView.b(animationView, flag);
    }

    public Object invoke(Object object) {
        android.content.res.TypedArray typedArray = (android.content.res.TypedArray) object;
        this.a(typedArray);
        m6.E item = m6.E.a;
        return item;
    }
}
