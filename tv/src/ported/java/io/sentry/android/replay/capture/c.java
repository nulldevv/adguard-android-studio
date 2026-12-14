package io.sentry.android.replay.capture;

/** R8$$SyntheticClass */
public final class c implements Runnable {
    public final java.io.File e;

    public c(java.io.File file) {
        this.e = file;
    }

    public final void run() {
        java.io.File file = this.e;
        io.sentry.android.replay.capture.f.H(file);
    }
}
