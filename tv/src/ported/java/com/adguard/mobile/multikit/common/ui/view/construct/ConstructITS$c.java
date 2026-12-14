package com.adguard.mobile.multikit.common.ui.view.construct;

/** ConstructITS.kt */
public final class ConstructITS$c extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS e;

    public ConstructITS$c(com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS constructITS) {
        super(1);
        this.e = constructITS;
    }

    public final void a(CharSequence charSequence) {
        com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS constructITS = this.e;
        com.adguard.mobile.multikit.common.ui.view.construct.wrapper.text.b item = com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS.m(constructITS);
        if (item == null) {
            return;
        }
        item.setMiddleTitle(charSequence);
    }

    public Object invoke(Object object) {
        CharSequence charSequence = (CharSequence) object;
        this.a(charSequence);
        m6.E item = m6.E.a;
        return item;
    }
}
