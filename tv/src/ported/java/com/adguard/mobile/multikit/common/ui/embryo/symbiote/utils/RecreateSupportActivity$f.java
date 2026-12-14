package com.adguard.mobile.multikit.common.ui.embryo.symbiote.utils;

/** DI.kt */
public final class RecreateSupportActivity$f extends kotlin.jvm.internal.r implements B6.a {
    public final String e;

    public RecreateSupportActivity$f(String text) {
        super(0);
        this.e = text;
    }

    public final Object invoke() {
        y2.d item = y2.d.a;
        Class type = p2.e.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.G.b(type);
        String text = this.e;
        return item.f((Object) kClass, text);
    }
}
