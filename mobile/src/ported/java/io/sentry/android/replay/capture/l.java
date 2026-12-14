package io.sentry.android.replay.capture;

/** R8$$SyntheticClass */
public final class l implements Runnable {
    public final io.sentry.android.replay.capture.m e;
    public final kotlin.jvm.functions.Function2 i;
    public final long j;
    public final int k;
    public final int l;

    public l(io.sentry.android.replay.capture.m item, kotlin.jvm.functions.Function2 function2, long value, int value2, int value3) {
        this.e = item;
        this.i = function2;
        this.j = value;
        this.k = value2;
        this.l = value3;
    }

    public final void run() {
        io.sentry.android.replay.capture.m item = this.e;
        kotlin.jvm.functions.Function2 function2 = this.i;
        long value = this.j;
        int value2 = this.k;
        int value3 = this.l;
        io.sentry.android.replay.capture.m.F(item, function2, value, value2, value3);
    }
}
