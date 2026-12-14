package com.adguard.android.management.periodic_update;

/** DI.kt */
public final class PeriodicUpdateWorker$f extends kotlin.jvm.internal.r implements t7.a {
    public final String e;

    public PeriodicUpdateWorker$f(String text) {
        super(0);
        this.e = text;
    }

    public final Object invoke() {
        v3.d item = v3.d.a;
        Class type = G3.a.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.H.b(type);
        String text = this.e;
        return item.f((Object) kClass, text);
    }
}
