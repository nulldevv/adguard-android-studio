package io.sentry.android.replay.capture;

/** BufferCaptureStrategy.kt */
public final class f$b extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final io.sentry.android.replay.capture.f e;
    public final kotlin.jvm.functions.Function1 i;

    public f$b(io.sentry.android.replay.capture.f item, kotlin.jvm.functions.Function1 function1) {
        super(1);
        this.e = item;
        this.i = function1;
    }

    public final void a(io.sentry.android.replay.capture.h$c segment) {
        kotlin.jvm.internal.p.f((Object) segment, "segment");
        io.sentry.android.replay.capture.f item = this.e;
        java.util.List list = io.sentry.android.replay.capture.f.K(item);
        io.sentry.android.replay.capture.f.I(item, list);
        boolean flag = segment instanceof io.sentry.android.replay.capture.h$c$a;
        if (!flag) {
            return;
        }
        io.sentry.android.replay.capture.h$c$a item2 = (io.sentry.android.replay.capture.h$c$a) segment;
        io.sentry.android.replay.capture.f item3 = this.e;
        io.sentry.O item4 = io.sentry.android.replay.capture.f.L(item3);
        io.sentry.android.replay.capture.h$c$a.b(item2, item4, (io.sentry.C) null, 2, (Object) null);
        kotlin.jvm.functions.Function1 function1 = this.i;
        io.sentry.r2 item5 = item2.c();
        java.util.Date date = item5.g0();
        kotlin.jvm.internal.p.e((Object) date, "segment.replay.timestamp");
        function1.invoke((Object) date);
    }

    public Object invoke(Object object) {
        io.sentry.android.replay.capture.h$c item = (io.sentry.android.replay.capture.h$c) object;
        this.a(item);
        m6.E item2 = m6.E.a;
        return item2;
    }
}
