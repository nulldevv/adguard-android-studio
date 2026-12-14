package io.sentry.android.replay.capture;

/** BufferCaptureStrategy.kt */
public final class f$d extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final io.sentry.android.replay.capture.f e;

    public f$d(io.sentry.android.replay.capture.f item) {
        super(1);
        this.e = item;
    }

    public final void a(io.sentry.android.replay.capture.h$c segment) {
        kotlin.jvm.internal.p.g((Object) segment, "segment");
        boolean flag = segment instanceof io.sentry.android.replay.capture.h$c$a;
        if (!flag) {
            return;
        }
        io.sentry.android.replay.capture.f item = this.e;
        java.util.List list = io.sentry.android.replay.capture.f.K(item);
        ((java.util.Collection) list).add((Object) segment);
        io.sentry.android.replay.capture.f item2 = this.e;
        int value = ((io.sentry.android.replay.capture.a) item2).m();
        int value2 = (value + 1);
        ((io.sentry.android.replay.capture.a) item2).l(value2);
    }

    public Object invoke(Object object) {
        io.sentry.android.replay.capture.h$c item = (io.sentry.android.replay.capture.h$c) object;
        this.a(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
