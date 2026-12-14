package io.sentry.android.replay;

/** ReplayCache.kt */
public final class h$e extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final long e;
    public final io.sentry.android.replay.h i;
    public final kotlin.jvm.internal.G j;

    public h$e(long value, io.sentry.android.replay.h item, kotlin.jvm.internal.G item2) {
        super(1);
        this.e = value;
        this.i = item;
        this.j = item2;
    }

    public final Boolean a(io.sentry.android.replay.i it) {
        kotlin.jvm.internal.p.g((Object) it, "it");
        long value = it.c();
        long value2 = this.e;
        int value3 = Long.compare(value, value2);
        if (value3 >= 0) {
            kotlin.jvm.internal.G item = this.j;
            Object object = item.e;
            if (object != null) {
                return Boolean.FALSE;
            }
            String text = it.a();
            item.e = text;
            return Boolean.FALSE;
        }
        io.sentry.android.replay.h item2 = this.i;
        java.io.File file = it.b();
        io.sentry.android.replay.h.f(item2, file);
        return Boolean.TRUE;
    }

    public Object invoke(Object object) {
        io.sentry.android.replay.i item = (io.sentry.android.replay.i) object;
        Boolean item2 = this.a(item);
        return item2;
    }
}
