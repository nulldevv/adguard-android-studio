package io.sentry.android.ndk;

/** R8$$SyntheticClass */
public final class c implements Runnable {
    public final io.sentry.android.ndk.f e;
    public final io.sentry.e i;

    public c(io.sentry.android.ndk.f item, io.sentry.e item2) {
        this.e = item;
        this.i = item2;
    }

    public final void run() {
        io.sentry.android.ndk.f item = this.e;
        io.sentry.e item2 = this.i;
        io.sentry.android.ndk.f.k(item, item2);
    }
}
