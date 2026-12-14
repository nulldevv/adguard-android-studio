package io.sentry.android.replay.capture;

/** SessionCaptureStrategy.kt */
public final class m$d extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final io.sentry.android.replay.capture.m e;
    public final java.io.File i;

    public m$d(io.sentry.android.replay.capture.m item, java.io.File file) {
        super(1);
        this.e = item;
        this.i = file;
    }

    public final void a(io.sentry.android.replay.capture.h$c segment) {
        kotlin.jvm.internal.p.g((Object) segment, "segment");
        boolean flag = segment instanceof io.sentry.android.replay.capture.h$c$a;
        if (!flag) {
            java.io.File file = this.i;
            io.sentry.util.e.a(file);
            return;
        }
        io.sentry.android.replay.capture.h$c$a item = (io.sentry.android.replay.capture.h$c$a) segment;
        io.sentry.android.replay.capture.m item2 = this.e;
        io.sentry.O item3 = io.sentry.android.replay.capture.m.I(item2);
        io.sentry.android.replay.capture.h$c$a.b(item, item3, (io.sentry.C) null, 2, (Object) null);
        java.io.File file2 = this.i;
        io.sentry.util.e.a(file2);
    }

    public Object invoke(Object object) {
        io.sentry.android.replay.capture.h$c item = (io.sentry.android.replay.capture.h$c) object;
        this.a(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
