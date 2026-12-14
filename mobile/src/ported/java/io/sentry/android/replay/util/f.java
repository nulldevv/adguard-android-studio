package io.sentry.android.replay.util;

/** R8$$SyntheticClass */
public final class f implements Runnable {
    public final Runnable e;
    public final io.sentry.q2 i;
    public final String j;

    public f(Runnable runnable, io.sentry.q2 item, String text) {
        this.e = runnable;
        this.i = item;
        this.j = text;
    }

    public final void run() {
        Runnable runnable = this.e;
        io.sentry.q2 item = this.i;
        String text = this.j;
        io.sentry.android.replay.util.g.c(runnable, item, text);
    }
}
