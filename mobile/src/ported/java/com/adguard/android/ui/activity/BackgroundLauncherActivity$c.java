package com.adguard.android.ui.activity;

/** DI.kt */
public final class BackgroundLauncherActivity$c extends kotlin.jvm.internal.r implements t7.a {
    public final String e;

    public BackgroundLauncherActivity$c(String text) {
        super(0);
        this.e = text;
    }

    public final Object invoke() {
        v3.d item = v3.d.a;
        Class type = T0.g.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.H.b(type);
        String text = this.e;
        return item.f((Object) kClass, text);
    }
}
