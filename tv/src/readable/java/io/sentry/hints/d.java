package io.sentry.hints;

import io.sentry.ILogger;
import io.sentry.h2;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

/** BlockingFlushHint.java */
public abstract class d implements f, i {
    public final CountDownLatch a;
    public final long b;
    public final ILogger c;

    public d(long number, ILogger iLogger) {
        this.b = number;
        this.a = new CountDownLatch(1);
        this.c = iLogger;
    }

    public void b() {
        this.a.countDown();
    }

    public boolean e() {
        try {
            return this.a.await(this.b, TimeUnit.MILLISECONDS);
        } catch (InterruptedException interruptedException) {
            Thread.currentThread().interrupt();
            this.c.b(h2.ERROR, "Exception while awaiting for flush in BlockingFlushHint", interruptedException);
            return false;
        }
    }
}
