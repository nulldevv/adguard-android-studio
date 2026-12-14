package com.adguard.mobile.multikit.common.ui.dsl.dialog.tv;

/** DI.kt */
public final class TvDialogBackgroundActivity$d extends kotlin.jvm.internal.r implements t7.a {
    public final String e;

    public TvDialogBackgroundActivity$d(String text) {
        super(0);
        this.e = text;
    }

    public final Object invoke() {
        v3.d item = v3.d.a;
        Class type = m3.e.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.H.b(type);
        String text = this.e;
        return item.f((Object) kClass, text);
    }
}
