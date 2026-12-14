package io.sentry.android.replay.capture;

/** R8$$SyntheticClass */
public final class e implements Runnable {
    public final io.sentry.android.replay.capture.f e;
    public final kotlin.jvm.functions.Function2 i;
    public final long j;

    public e(io.sentry.android.replay.capture.f item, kotlin.jvm.functions.Function2 function2, long value) {
        this.e = item;
        this.i = function2;
        this.j = value;
    }

    public final void run() {
        io.sentry.android.replay.capture.f item = this.e;
        kotlin.jvm.functions.Function2 function2 = this.i;
        long value = this.j;
        io.sentry.android.replay.capture.f.E(item, function2, value);
    }
}
