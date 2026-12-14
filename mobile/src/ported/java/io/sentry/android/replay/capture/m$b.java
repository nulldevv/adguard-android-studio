package io.sentry.android.replay.capture;

/** SessionCaptureStrategy.kt */
public final class m$b extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final io.sentry.android.replay.capture.m e;

    public m$b(io.sentry.android.replay.capture.m item) {
        super(1);
        this.e = item;
    }

    public final void a(io.sentry.android.replay.capture.h$c segment) {
        kotlin.jvm.internal.p.g((Object) segment, "segment");
        boolean flag = segment instanceof io.sentry.android.replay.capture.h$c$a;
        if (!flag) {
            return;
        }
        io.sentry.android.replay.capture.h$c$a item = (io.sentry.android.replay.capture.h$c$a) segment;
        io.sentry.android.replay.capture.m item2 = this.e;
        io.sentry.O item3 = io.sentry.android.replay.capture.m.I(item2);
        io.sentry.android.replay.capture.h$c$a.b(item, item3, (io.sentry.C) null, 2, (Object) null);
        io.sentry.android.replay.capture.m item4 = this.e;
        int value = ((io.sentry.android.replay.capture.a) item4).m();
        int value2 = (value + 1);
        ((io.sentry.android.replay.capture.a) item4).l(value2);
        io.sentry.android.replay.capture.m item5 = this.e;
        io.sentry.r2 item6 = item.c();
        java.util.Date date = item6.g0();
        ((io.sentry.android.replay.capture.a) item5).k(date);
    }

    public Object invoke(Object object) {
        io.sentry.android.replay.capture.h$c item = (io.sentry.android.replay.capture.h$c) object;
        this.a(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
