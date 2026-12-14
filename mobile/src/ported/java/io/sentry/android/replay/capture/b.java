package io.sentry.android.replay.capture;

/** R8$$SyntheticClass */
public final class b implements Runnable {
    public final io.sentry.android.replay.capture.f e;
    public final long i;
    public final java.util.Date j;
    public final io.sentry.protocol.r k;
    public final int l;
    public final int m;
    public final int n;
    public final kotlin.jvm.functions.Function1 o;

    public b(io.sentry.android.replay.capture.f item, long value, java.util.Date date, io.sentry.protocol.r item2, int value2, int value3, int value4, kotlin.jvm.functions.Function1 function1) {
        this.e = item;
        this.i = value;
        this.j = date;
        this.k = item2;
        this.l = value2;
        this.m = value3;
        this.n = value4;
        this.o = function1;
    }

    public final void run() {
        io.sentry.android.replay.capture.f item = this.e;
        long value = this.i;
        java.util.Date date = this.j;
        io.sentry.protocol.r item2 = this.k;
        int value2 = this.l;
        int value3 = this.m;
        int value4 = this.n;
        kotlin.jvm.functions.Function1 function1 = this.o;
        io.sentry.android.replay.capture.f.G(item, value, date, item2, value2, value3, value4, function1);
    }
}
