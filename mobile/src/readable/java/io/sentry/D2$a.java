package io.sentry;

import java.util.TimerTask;

/** SentryTracer.java */
public class D2$a extends TimerTask {
    public final D2 e;

    public D2$a(D2 value) {
        this.e = value;
    }

    public void run() {
        D2.D(this.e);
    }
}
