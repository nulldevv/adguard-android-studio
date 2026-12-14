package com.adguard.mobile.multikit.common.ui.behavior;

/** SuperBottomSheetBehavior.kt */
public final class SuperBottomSheetBehavior$k extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final android.view.View e;

    public SuperBottomSheetBehavior$k(android.view.View view) {
        super(1);
        this.e = view;
    }

    public final Integer a(android.view.View it) {
        kotlin.jvm.internal.p.f((Object) it, "it");
        android.view.View view = this.e;
        int value = view.getHeight();
        return Integer.valueOf(value);
    }

    public Object invoke(Object object) {
        android.view.View view = (android.view.View) object;
        Integer integer = this.a(view);
        return integer;
    }
}
