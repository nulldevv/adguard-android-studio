package com.adguard.mobile.multikit.common.ui.view.collapsing;

/** CollapsingView.kt */
public final class CollapsingView$d extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView e;

    public CollapsingView$d(com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView collapsingView) {
        super(1);
        this.e = collapsingView;
    }

    public final void a(android.content.res.TypedArray typedArray) {
        kotlin.jvm.internal.p.g((Object) typedArray, "$this$useStyledAttributes");
        com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView collapsingView = this.e;
        int value = i3.j.M;
        int value2 = typedArray.getResourceId(value, 0);
        com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView.d(collapsingView, value2);
        com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView collapsingView2 = this.e;
        int value3 = i3.j.K;
        int value4 = typedArray.getResourceId(value3, 0);
        com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView.c(collapsingView2, value4);
        com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView collapsingView3 = this.e;
        int value5 = i3.j.N;
        com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView$FadeStrategy fadeStrategy = com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView$FadeStrategy.FadeInFadeOut;
        com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView$FadeStrategy$Companion companion = com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView$FadeStrategy.Companion;
        com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView$d$a item = new com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView$d$a((Object) companion);
        x5.e item2 = com.adguard.mobile.multikit.common.ui.extension.o.g(typedArray, value5, (x5.e) fadeStrategy, (kotlin.jvm.functions.Function1) item);
        com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView$FadeStrategy fadeStrategy2 = (com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView$FadeStrategy) item2;
        com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView.e(collapsingView3, fadeStrategy2);
        com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView collapsingView4 = this.e;
        int value6 = i3.j.L;
        float value7 = typedArray.getFloat(value6, 0.0f);
        com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView.f(collapsingView4, value7);
        com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView collapsingView5 = this.e;
        int value8 = i3.j.O;
        int value9 = typedArray.getInt(value8, 0);
        if (value9 == 0) {
            com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView.h(collapsingView5, 48);
            com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView collapsingView6 = this.e;
            int value10 = i3.j.P;
            int value11 = typedArray.getInt(value10, -1);
            Integer integer = Integer.valueOf(value11);
            int value12 = ((Number) integer).intValue();
            if (value12 == -1) {
                com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView.g(collapsingView6, (Integer) null);
                return;
            }
            com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView.g(collapsingView6, integer);
            return;
        }
        if (value9 == 1) {
            com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView.h(collapsingView5, 80);
            com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView collapsingView7 = this.e;
            int value13 = i3.j.P;
            int value14 = typedArray.getInt(value13, -1);
            Integer integer2 = Integer.valueOf(value14);
            int value15 = ((Number) integer2).intValue();
            if (value15 == -1) {
                com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView.g(collapsingView7, (Integer) null);
                return;
            }
            com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView.g(collapsingView7, integer2);
            return;
        }
        com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView.h(collapsingView5, 48);
        com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView collapsingView8 = this.e;
        int value16 = i3.j.P;
        int value17 = typedArray.getInt(value16, -1);
        Integer integer3 = Integer.valueOf(value17);
        int value18 = ((Number) integer3).intValue();
        if (value18 == -1) {
            com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView.g(collapsingView8, (Integer) null);
            return;
        }
        com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView.g(collapsingView8, integer3);
    }

    public Object invoke(Object object) {
        android.content.res.TypedArray typedArray = (android.content.res.TypedArray) object;
        this.a(typedArray);
        e7.E item = e7.E.a;
        return item;
    }
}
