package io.sentry.android.replay;

/** ReplayCache.kt */
public final class h$d extends kotlin.jvm.internal.r implements B6.a {
    public final io.sentry.android.replay.h e;

    public h$d(io.sentry.android.replay.h item) {
        super(0);
        this.e = item;
    }

    public final java.io.File a() {
        io.sentry.android.replay.h$a item = io.sentry.android.replay.h.r;
        io.sentry.android.replay.h item2 = this.e;
        io.sentry.q2 item3 = io.sentry.android.replay.h.i(item2);
        io.sentry.android.replay.h item4 = this.e;
        io.sentry.protocol.r item5 = io.sentry.android.replay.h.m(item4);
        return item.d(item3, item5);
    }

    public Object invoke() {
        java.io.File file = this.a();
        return file;
    }
}
