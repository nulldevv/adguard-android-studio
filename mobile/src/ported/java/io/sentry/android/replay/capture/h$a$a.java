package io.sentry.android.replay.capture;

/** CaptureStrategy.kt */
public final class h$a$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final java.util.Date e;
    public final java.util.List i;

    public h$a$a(java.util.Date date, java.util.List list) {
        super(1);
        this.e = date;
        this.i = list;
    }

    public final void a(io.sentry.rrweb.b event) {
        kotlin.jvm.internal.p.g((Object) event, "event");
        long value = event.e();
        java.util.Date date = this.e;
        long value2 = date.getTime();
        int value3 = Long.compare(value, value2);
        if (value3 < 0) {
            return;
        }
        java.util.List list = this.i;
        ((java.util.Collection) list).add((Object) event);
    }

    public Object invoke(Object object) {
        io.sentry.rrweb.b item = (io.sentry.rrweb.b) object;
        this.a(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
