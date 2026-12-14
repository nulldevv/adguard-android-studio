package io.sentry.android.replay;

/** ReplayIntegration.kt */
public final class ReplayIntegration$b extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final io.sentry.android.replay.ReplayIntegration e;

    public ReplayIntegration$b(io.sentry.android.replay.ReplayIntegration replayIntegration) {
        super(1);
        this.e = replayIntegration;
    }

    public final void a(java.util.Date newTimestamp) {
        kotlin.jvm.internal.p.f((Object) newTimestamp, "newTimestamp");
        io.sentry.android.replay.ReplayIntegration replayIntegration = this.e;
        io.sentry.android.replay.capture.h item = io.sentry.android.replay.ReplayIntegration.W(replayIntegration);
        if (item != null) {
            io.sentry.android.replay.ReplayIntegration replayIntegration2 = this.e;
            io.sentry.android.replay.capture.h item2 = io.sentry.android.replay.ReplayIntegration.W(replayIntegration2);
            if (item2 == null) {
                kotlin.jvm.internal.p.c((Object) null);
                int value = ((Integer) 0).intValue();
                int value2 = (value + 1);
                item.l(value2);
                io.sentry.android.replay.ReplayIntegration replayIntegration3 = this.e;
                io.sentry.android.replay.capture.h item3 = io.sentry.android.replay.ReplayIntegration.W(replayIntegration3);
                if (item3 != null) {
                    item3.k(newTimestamp);
                    return;
                }
                return;
            }
            int value3 = item2.m();
            Integer integer = Integer.valueOf(value3);
            kotlin.jvm.internal.p.c((Object) integer);
            int value4 = integer.intValue();
            int value5 = (value4 + 1);
            item.l(value5);
            io.sentry.android.replay.ReplayIntegration replayIntegration4 = this.e;
            io.sentry.android.replay.capture.h item4 = io.sentry.android.replay.ReplayIntegration.W(replayIntegration4);
            if (item4 != null) {
                item4.k(newTimestamp);
                return;
            }
            return;
        }
        io.sentry.android.replay.ReplayIntegration replayIntegration5 = this.e;
        io.sentry.android.replay.capture.h item5 = io.sentry.android.replay.ReplayIntegration.W(replayIntegration5);
        if (item5 != null) {
            item5.k(newTimestamp);
            return;
        }
    }

    public Object invoke(Object object) {
        java.util.Date date = (java.util.Date) object;
        this.a(date);
        m6.E item = m6.E.a;
        return item;
    }
}
