package io.sentry.android.replay.util;

/** R8$$SyntheticClass */
public final class k implements Runnable {
    public final io.sentry.android.replay.util.l e;
    public final io.sentry.a1 i;
    public final io.sentry.android.replay.h j;

    public k(io.sentry.android.replay.util.l item, io.sentry.a1 item2, io.sentry.android.replay.h item3) {
        this.e = item;
        this.i = item2;
        this.j = item3;
    }

    public final void run() {
        io.sentry.android.replay.util.l item = this.e;
        io.sentry.a1 item2 = this.i;
        io.sentry.android.replay.h item3 = this.j;
        io.sentry.android.replay.util.l.a(item, item2, item3);
    }
}
