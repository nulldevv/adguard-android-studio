package io.sentry;

import io.sentry.hints.e;
import io.sentry.hints.g;
import io.sentry.hints.i;
import io.sentry.hints.k;
import io.sentry.hints.p;
import java.util.Queue;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

/** DirectoryProcessor.java */
public final class p$a implements e, k, p, i, g {
    public boolean a = false;
    public boolean b = false;
    public final CountDownLatch c;
    public final long d;
    public final ILogger e;
    public final String f;
    public final Queue g;

    public p$a(long number, ILogger iLogger, String text, Queue queue) {
        this.d = number;
        this.f = text;
        this.g = queue;
        this.c = new CountDownLatch(1);
        this.e = iLogger;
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

    public void d() {
        this.g.add(this.f);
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
}
