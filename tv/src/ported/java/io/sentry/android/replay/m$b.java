package io.sentry.android.replay;

/** Windows.kt */
public final class m$b extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public static final io.sentry.android.replay.m$b e;

    static {
        io.sentry.android.replay.m$b item = new io.sentry.android.replay.m$b();
        e = item;
    }

    public m$b() {
        super(1);
    }

    public final java.util.ArrayList a(java.util.ArrayList mViews) {
        kotlin.jvm.internal.p.f((Object) mViews, "mViews");
        java.util.ArrayList arrayList = io.sentry.android.replay.m.b();
        arrayList.addAll((java.util.Collection) mViews);
        return arrayList;
    }

    public Object invoke(Object object) {
        java.util.ArrayList arrayList = (java.util.ArrayList) object;
        java.util.ArrayList arrayList2 = this.a(arrayList);
        return arrayList2;
    }
}
