package io.sentry.transport;

import java.util.concurrent.TimeUnit;

/** ReusableCountLatch.java */
public final class A {
    public final A$a a;

    public A() {
        this(0);
    }

    public A(int number) {
        if (number >= 0) {
            this.a = new A$a(number);
        } else {
            StringBuilder builder = new StringBuilder();
            builder.append("negative initial count '");
            builder.append(number);
            builder.append("' is not allowed");
            throw new IllegalArgumentException(builder.toString());
        }
    }

    public void a() {
        A$a.b(this.a);
    }

    public int b() {
        return A$a.a(this.a);
    }

    public void c() {
        A$a.c(this.a);
    }

    public boolean d(long number, TimeUnit timeUnit) throws java.lang.InterruptedException {
        return this.a.tryAcquireSharedNanos(1, timeUnit.toNanos(number));
    }
}
