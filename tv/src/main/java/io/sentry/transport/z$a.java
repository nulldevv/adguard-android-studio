package io.sentry.transport;

import java.util.TimerTask;

/** RateLimiter.java */
public class z$a extends TimerTask {
    public final z e;

    public z$a(z value) {
        this.e = value;
    }

    public void run() {
        z.m(this.e);
    }
}
