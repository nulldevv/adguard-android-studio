package io.sentry;

import java.util.TimerTask;

/** SentryTracer.java */
public class D2$b extends TimerTask {
    public final D2 e;

    public D2$b(D2 value) {
        this.e = value;
    }

    public void run() {
        D2.E(this.e);
    }
}
