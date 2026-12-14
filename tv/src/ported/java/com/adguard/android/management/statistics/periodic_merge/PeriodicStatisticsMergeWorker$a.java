package com.adguard.android.management.statistics.periodic_merge;

/** DI.kt */
public final class PeriodicStatisticsMergeWorker$a extends kotlin.jvm.internal.r implements B6.a {
    public final String e;

    public PeriodicStatisticsMergeWorker$a(String text) {
        super(0);
        this.e = text;
    }

    public final Object invoke() {
        y2.d item = y2.d.a;
        Class type = Y0.a.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.G.b(type);
        String text = this.e;
        return item.f((Object) kClass, text);
    }
}
