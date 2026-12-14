package com.adguard.mobile.multikit.common.ui.view.collapsing;

/** CollapsingView.kt */
public final class CollapsingView$d$a extends kotlin.jvm.internal.a implements kotlin.jvm.functions.Function1 {
    public CollapsingView$d$a(Object object) {
        super(1, object, com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView$FadeStrategy$Companion.class, "ofOrNull", "ofOrNull(ILjava/lang/String;)Lcom/adguard/mobile/multikit/common/utils/Countable;", 0);
    }

    public final com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView$FadeStrategy a(int value) {
        Object object = this.e;
        com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView$FadeStrategy$Companion companion = (com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView$FadeStrategy$Companion) object;
        x5.e item = x5.e$a.ofOrNull$default((x5.e$a) companion, value, (String) null, 2, (Object) null);
        return (com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView$FadeStrategy) item;
    }

    public Object invoke(Object object) {
        Number number = (Number) object;
        int value = number.intValue();
        com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView$FadeStrategy fadeStrategy = this.a(value);
        return fadeStrategy;
    }
}
