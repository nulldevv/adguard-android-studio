package io.sentry.android.replay.capture;

/** BufferCaptureStrategy.kt */
public final class f$e extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final long e;
    public final io.sentry.android.replay.capture.f i;
    public final kotlin.jvm.internal.D j;

    public f$e(long value, io.sentry.android.replay.capture.f item, kotlin.jvm.internal.D item2) {
        super(1);
        this.e = value;
        this.i = item;
        this.j = item2;
    }

    public final Boolean a(io.sentry.android.replay.capture.h$c$a it) {
        kotlin.jvm.internal.p.g((Object) it, "it");
        io.sentry.r2 item = it.c();
        java.util.Date date = item.g0();
        long value = date.getTime();
        long value2 = this.e;
        int value3 = Long.compare(value, value2);
        if (value3 >= 0) {
            return Boolean.FALSE;
        }
        io.sentry.android.replay.capture.f item2 = this.i;
        int value4 = ((io.sentry.android.replay.capture.a) item2).m();
        int value5 = (value4 + -1);
        ((io.sentry.android.replay.capture.a) item2).l(value5);
        io.sentry.android.replay.capture.f item3 = this.i;
        io.sentry.r2 item4 = it.c();
        java.io.File file = item4.h0();
        io.sentry.android.replay.capture.f.J(item3, file);
        kotlin.jvm.internal.D item5 = this.j;
        item5.e = true;
        return Boolean.TRUE;
    }

    public Object invoke(Object object) {
        io.sentry.android.replay.capture.h$c$a item = (io.sentry.android.replay.capture.h$c$a) object;
        Boolean item2 = this.a(item);
        return item2;
    }
}
