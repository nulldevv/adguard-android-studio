package io.sentry.android.core;

/** R8$$SyntheticClass */
public final class f implements Runnable {
    public final io.sentry.android.core.h e;
    public final Runnable i;
    public final String j;

    public f(io.sentry.android.core.h item, Runnable runnable, String text) {
        this.e = item;
        this.i = runnable;
        this.j = text;
    }

    public final void run() {
        io.sentry.android.core.h item = this.e;
        Runnable runnable = this.i;
        String text = this.j;
        io.sentry.android.core.h.c(item, runnable, text);
    }
}
