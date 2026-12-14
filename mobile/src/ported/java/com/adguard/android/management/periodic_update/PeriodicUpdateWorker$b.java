package com.adguard.android.management.periodic_update;

/** DI.kt */
public final class PeriodicUpdateWorker$b extends kotlin.jvm.internal.r implements t7.a {
    public final String e;

    public PeriodicUpdateWorker$b(String text) {
        super(0);
        this.e = text;
    }

    public final Object invoke() {
        v3.d item = v3.d.a;
        Class type = J0.c.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.H.b(type);
        String text = this.e;
        return item.f((Object) kClass, text);
    }
}
