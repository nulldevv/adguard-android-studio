package io.sentry.android.core;

import io.sentry.ILogger;
import io.sentry.h2;
import io.sentry.hints.b;
import io.sentry.hints.e;
import io.sentry.hints.i;
import io.sentry.hints.j;
import io.sentry.hints.k;
import io.sentry.hints.p;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

/** EnvelopeFileObserver.java */
public final class c0$a implements e, k, p, i, b, j {
    public boolean a;
    public boolean b;
    public CountDownLatch c;
    public final long d;
    public final ILogger e;

    public c0$a(long number, ILogger iLogger) {
        this.reset();
        this.d = number;
        this.e = (ILogger)io.sentry.util.p.c(iLogger, "ILogger is required.");
    }

    public boolean a() {
        return this.a;
    }

    public void b(boolean flag) {
        this.b = flag;
        this.c.countDown();
    }

    public void c(boolean flag) {
        this.a = flag;
    }

    public boolean e() {
        try {
            return this.c.await(this.d, TimeUnit.MILLISECONDS);
        } catch (InterruptedException interruptedException) {
            Thread.currentThread().interrupt();
            this.e.b(h2.ERROR, "Exception while awaiting on lock.", interruptedException);
            return false;
        }
    }

    public boolean f() {
        return this.b;
    }

    public void reset() {
        this.c = new CountDownLatch(1);
        this.a = false;
        this.b = false;
    }
}
