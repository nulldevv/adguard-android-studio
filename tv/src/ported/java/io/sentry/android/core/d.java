package io.sentry.android.core;

/** R8$$SyntheticClass */
public final class d implements Runnable {
    public final io.sentry.android.core.h e;
    public final android.app.Activity i;

    public d(io.sentry.android.core.h item, android.app.Activity activity) {
        this.e = item;
        this.i = activity;
    }

    public final void run() {
        io.sentry.android.core.h item = this.e;
        android.app.Activity activity = this.i;
        io.sentry.android.core.h.b(item, activity);
    }
}
